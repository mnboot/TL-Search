package basic_search;

import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.BasicSearch.BasicSearch;
import com.mnboot.search.BasicSearch.Print;
import com.mnboot.search.BasicSearch.WordFrequencyDB;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FastSearchTest {
    @Test
    public void secondtest() throws IOException {
        HtmlDatabase Db = new HtmlDatabaseInMemory();
        Scraper scraper = new Scraper(Db);
        ArrayList<WordFrequencyDB> dbInstantRetrive = new ArrayList<>();

        HtmlDocument document1 = scraper.getHtmlFromURL("https://en.wikipedia.org/wiki/Java_(programming_language)");
        HtmlDocument document2 = scraper.getHtmlFromURL("https://en.wikipedia.org/wiki/Jakarta_EE");
        HtmlDocument document3 = scraper.getHtmlFromURL("https://www.w3schools.com/java/");
        HtmlDocument document4 = scraper.getHtmlFromURL("https://en.wikipedia.org/wiki/Kuwait");
        BasicSearch Search = new BasicSearch(scraper);

        long startTime = System.nanoTime();
        List<HtmlDocument> result = Search.search("what is java", 3);
        long endTime = System.nanoTime();
        long elapsedNanos = endTime - startTime;
        double elapsedMillis = elapsedNanos / 1_000_000.0;
        Print.PrintAllDatas(Search.getDbInstantRetrive(), true);

    }
}
