package search;

import com.mnboot.TUI.TUI;
import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.AdvanceSearch.Search;
import org.junit.jupiter.api.Test;

import java.util.List;

import static search.Dataset.getHardCodedDataSet;

public class SandboxedTest {

    public static void main(){
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataSet());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);
        String input = IO.readln("Enter search query: ");
        List<HtmlDocument> res = search.search(input, 10);

        TUI.printAllWeb(res);

    }
}
