package search;

import com.mnboot.TUI.TUI;
import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.AdvanceSearch.Search;
import com.mnboot.search.Searchable;
import org.junit.jupiter.api.Test;
import static search.Dataset.getHardCodedDataSet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdvanceSearchTest {


    @Test
    public void firstTest() throws IOException {
        HtmlDatabase Db = new HtmlDatabaseInMemory();
        Scraper scraper = new Scraper(Db);
        scraper.getHtmlFromURL("https://en.wikipedia.org/wiki/Java_(programming_language)");
        scraper.getHtmlFromURL("https://en.wikipedia.org/wiki/Jakarta_EE");
        scraper.getHtmlFromURL("https://www.w3schools.com/java/");
        scraper.getHtmlFromURL("https://en.wikipedia.org/wiki/Kuwait");
        Searchable search = new Search(scraper);

        List<HtmlDocument> result = search.search("what is java", 3);
        TUI.printAllWeb(result);
    }



    /**
     *
     */
    @Test
    public void unnecessaryRepetition(){
        HtmlDatabase db = new HtmlDatabaseInMemory();
        db.insertAll(
                new HtmlDocument(
                        "http://a.com",
                        "Java",
                        "Java programming is useful"
                ),
                new HtmlDocument(
                        "http://b.com",
                        "Java",
                        "Java Java Java Java Java Java Java Java Java" // spam URL which could interfere with good results
                ),
                new HtmlDocument(
                        "http://c.com",
                        "Python",
                        "Python programming language"
                )
        );

        Scraper sc = new Scraper(db);
        Searchable search = new Search(sc);
        List<HtmlDocument> htmls = search.search("java programming", 10); // searching for java which could
        TUI.printAllWeb(htmls);

        // is "Java programming is useful" document the first?
        assertEquals(db.getAll().getFirst(), htmls.getFirst());


    }
}
