package search;


import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.AdvanceSearch.Search;
import com.mnboot.search.BasicSearch.BasicSearch;
import com.mnboot.search.Searchable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Edge-case tests for the search implementation.
 * Each test loads its own small dataset with useData(...), so the tests
 * are independent and every expected ranking can be verified by hand.
 */
public class BasicSearchEdgeCaseTest {

    private static final int LIMIT = 10;

    private BasicSearch search;          // the concrete class that has setScraper
    private Searchable searchable;  // the type the tests actually call

    @BeforeEach
    void setUp() {
        // Start with an empty database; every test swaps in its own data.
        Scraper scraper = new Scraper(new HtmlDatabaseInMemory(new ArrayList<>()));
        search = new BasicSearch(scraper);
        searchable = search;
    }

    // ---------- helpers ----------

    private void useData(List<HtmlDocument> docs) {
        HtmlDatabase db = new HtmlDatabaseInMemory(new ArrayList<>(docs));
        search.setscraper(new Scraper(db));
        searchable = search;
    }

    private static HtmlDocument doc(String url, String title, String body) {
        return new HtmlDocument(url, title, body);
    }

    /** Mirrors the project's URL rule: strip the http/https protocol and the www. subdomain. */
    private static String norm(String url) {
        return url.replaceFirst("^https?://", "").replaceFirst("^www\\.", "");
    }

    /** Result URLs in rank order, normalized so tests pass whether or not getUrl() is already normalized. */
    private static List<String> urls(List<HtmlDocument> results) {
        return results.stream().map(d -> norm(d.getUrl())).collect(Collectors.toList());
    }

    // ---------- tests ----------

    /** 1. The obviously best document must be ranked first, and irrelevant ones must not appear. */
    @Test
    void exactTitleAndBodyMatchRanksFirst() {
        useData(List.of(
                doc("https://a.com/gardening", "Gardening Tips", "Water your plants and prune the roses."),
                doc("https://a.com/bst", "Binary Search Tree",
                        "A binary search tree stores keys in sorted order."),
                doc("https://a.com/hash", "Hash Table", "A hash table maps keys to values.")
        ));

        List<HtmlDocument> results = searchable.search("binary search tree", LIMIT);

        assertFalse(results.isEmpty(), "A matching document exists, so results must not be empty");
        assertEquals(norm("https://a.com/bst"), norm(results.get(0).getUrl()));
        assertFalse(urls(results).contains(norm("https://a.com/gardening")),
                "A document with no query terms must not be returned");
    }

    /** 2. A query that matches nothing returns an empty list, not null and not an exception. */
    @Test
    void queryWithNoMatchReturnsEmptyList() {
        useData(List.of(
                doc("https://a.com/1", "Java Tutorial", "Learn Java programming."),
                doc("https://a.com/2", "Python Guide", "Learn Python programming.")
        ));

        List<HtmlDocument> results = assertDoesNotThrow(() -> searchable.search("quantum", LIMIT));

        assertNotNull(results);
        assertTrue(results.isEmpty(), "No document contains 'quantum'");
    }

    /** 3. Empty, blank, and whitespace-only queries must not crash the search. */
    @Test
    void emptyAndBlankQueriesDoNotCrash() {
        useData(List.of(doc("https://a.com/1", "Java Tutorial", "Learn Java programming.")));

        for (String query : new String[]{"", " ", "     ", "\t\n"}) {
            List<HtmlDocument> results = assertDoesNotThrow(
                    () -> searchable.search(query, LIMIT),
                    "Query '" + query.replace("\n", "\\n").replace("\t", "\\t") + "' threw an exception");
            assertNotNull(results);
            assertTrue(results.size() <= LIMIT);
        }
    }

    /** 4. Upper, lower, and mixed case must give identical, non-empty results. */
    @Test
    void searchIsCaseInsensitive() {
        useData(List.of(
                doc("https://a.com/java", "Java Tutorial", "Java is a programming language."),
                doc("https://a.com/python", "Python Guide", "Python is a programming language.")
        ));

        List<String> lower = urls(searchable.search("java", LIMIT));
        List<String> upper = urls(searchable.search("JAVA", LIMIT));
        List<String> mixed = urls(searchable.search("JaVa", LIMIT));

        assertFalse(lower.isEmpty());
        assertEquals(lower, upper);
        assertEquals(lower, mixed);
        assertEquals(norm("https://a.com/java"), lower.get(0));
    }

    /** 5. The result limit is respected: never more than requested, and fewer if fewer match. */
    @Test
    void resultLimitIsRespected() {
        List<HtmlDocument> docs = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            docs.add(doc("https://a.com/" + i, "Java Topic " + i, "Java programming lesson number " + i));
        }
        useData(docs);

        assertEquals(5, searchable.search("java", 5).size(), "limit 5 must return exactly 5 here");
        assertEquals(1, searchable.search("java", 1).size());
        assertEquals(20, searchable.search("java", 100).size(),
                "A limit larger than the number of matches returns every match");
        assertTrue(searchable.search("java", 0).isEmpty(), "limit 0 must return nothing");
    }

    /** 6. A document matching more of the query terms must outrank one matching fewer. */
    @Test
    void documentMatchingMoreQueryTermsOutranksFewer() {
        useData(List.of(
                doc("https://a.com/history", "Java History", "Java was created in 1995."),
                doc("https://a.com/both", "Java Streams", "Learn how to use Java streams."),
                doc("https://a.com/other", "Cooking", "How to bake bread at home.")
        ));

        List<HtmlDocument> results = searchable.search("java streams", LIMIT);

        assertEquals(norm("https://a.com/both"), norm(results.get(0).getUrl()),
                "The page containing both 'java' and 'streams' must be first");
        assertFalse(urls(results).contains(norm("https://a.com/other")));
    }

    /** 7. EXPLOIT CHECK: keyword stuffing must not beat a genuinely relevant page. */
    @Test
    void keywordStuffingDoesNotBeatRelevantDocument() {
        String spamBody = "java ".repeat(500);
        useData(List.of(
                doc("https://spam.com", "Buy cheap stuff", spamBody),
                doc("https://good.com", "Java Streams Guide",
                        "Java streams let you process collections of data with map, filter, and reduce.")
        ));

        List<HtmlDocument> results = searchable.search("java streams", LIMIT);

        assertFalse(results.isEmpty());
        assertEquals(norm("https://good.com"), norm(results.get(0).getUrl()),
                "A page that only repeats 'java' must not outrank a page covering both query terms");
    }

    /** 8. EXPLOIT CHECK: flooding a page with common words must not beat the relevant page. */
    @Test
    void stopWordFloodingDoesNotBeatRelevantDocument() {
        String floodBody = "what is what is what is what is what is what is what is what is "
                + "the the the a a a is is is what what what";
        useData(List.of(
                doc("https://flood.com", "Gardening", floodBody),
                doc("https://java.com", "Java", "Java is a high-level programming language.")
        ));

        List<HtmlDocument> results = searchable.search("What is java", LIMIT);

        assertFalse(results.isEmpty());
        assertEquals(norm("https://java.com"), norm(results.get(0).getUrl()),
                "The page about Java must outrank a page full of 'what is'");
    }

    /** 9. Special characters and regex syntax must not crash the search or match everything. */
    @Test
    void specialCharactersDoNotCrashOrMatchEverything() {
        List<HtmlDocument> docs = List.of(
                doc("https://a.com/1", "Java Tutorial", "Learn Java programming."),
                doc("https://a.com/2", "Python Guide", "Learn Python programming."),
                doc("https://a.com/3", "Cooking", "How to bake bread at home.")
        );
        useData(docs);

        String[] hostileQueries = {".*", "(", "O(log n)", "\\", "java$", "^java", "%00", "<script>", "💥"};

        for (String query : hostileQueries) {
            List<HtmlDocument> results = assertDoesNotThrow(
                    () -> searchable.search(query, LIMIT), "Query '" + query + "' threw an exception");
            assertNotNull(results);
            assertTrue(results.size() < docs.size(),
                    "Query '" + query + "' must not match every document");
        }
    }

    /** 10. Same query on same data gives identical order every time, with no duplicate URLs. */
    @Test
    void resultsAreDeterministicAndHaveNoDuplicates() {
        List<HtmlDocument> docs = new ArrayList<>();
        // Identical content on purpose: forces ties, which must still be broken the same way.
        for (int i = 0; i < 6; i++) {
            docs.add(doc("https://a.com/" + i, "Java Basics", "Java is a programming language."));
        }
        useData(docs);

        List<String> first = urls(searchable.search("java programming", LIMIT));
        for (int run = 0; run < 5; run++) {
            assertEquals(first, urls(searchable.search("java programming", LIMIT)),
                    "Ranking changed between runs " + (run + 1));
        }
        assertEquals(first.size(), first.stream().distinct().count(),
                "The same URL must not appear twice in one result list");
    }
}