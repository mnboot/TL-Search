package search;


import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.AdvanceSearch.Search;
import com.mnboot.search.BasicSearch.BasicSearch;
import com.mnboot.search.Searchable;
import org.junit.jupiter.api.*;

import java.util.ArrayList;

import static search.Dataset.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BasicSearchPerformanceTest {

    private static final String QUERY = "What is java";
    private static final int LIMIT = 100;

    private BasicSearch search;          // the concrete class that has setScraper
    private Searchable searchable;  // the type the tests actually call
    private String testName;        // name of the test method currently running

    @BeforeEach
    void setUp(TestInfo info) {
        testName = info.getTestMethod().map(m -> m.getName()).orElse("unknown");
        // Start with an empty database; every test swaps in its own data with setScraper.
        Scraper scraper = new Scraper(new HtmlDatabaseInMemory(new ArrayList<>()));
        search = new BasicSearch(scraper);
        searchable = search;
    }

    // ---------- helpers ----------

    private void useData(ArrayList<HtmlDocument> docs) {
        HtmlDatabase db = new HtmlDatabaseInMemory(docs);
        search.setScraper(new Scraper(db));
        searchable = search;
    }

    /** Times only the search call; loading the data is not included in the measurement. */
    private void timeSearch(ArrayList<HtmlDocument> docs) {
        useData(docs);

        long start = System.nanoTime();
        searchable.search(QUERY, LIMIT);
        long end = System.nanoTime();

        System.out.println(testName + " -> time: " + (end - start) / 1_000 + " μs");
    }

    // ---------- tests ----------

    @Test
    @Order(1)
    public void testPerformance10() {
        timeSearch(getHardCodedDataSet10());
    }

    @Test
    @Order(2)
    public void testPerformance20() {
        timeSearch(getHardCodedDataSet20());
    }

    @Test
    @Order(3)
    public void testPerformance30() {
        timeSearch(getHardCodedDataSet30());
    }

    @Test
    @Order(4)
    public void testPerformance40() {
        timeSearch(getHardCodedDataSet40());
    }

    @Test
    @Order(5)
    public void testPerformance50() {
        timeSearch(getHardCodedDataSet50());
    }

    @Test
    @Order(6)
    public void testPerformance50words() {
        System.out.println("======================");
        timeSearch(getHardCodedDataset50Words());
    }

    @Test
    @Order(7)
    public void testPerformance100words() {
        timeSearch(getHardCodedDataset100Words());
    }

    @Test
    @Order(8)
    public void testPerformance150words() {
        timeSearch(getHardCodedDataset150Words());
    }
}