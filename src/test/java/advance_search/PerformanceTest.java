package advance_search;

import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.AdvanceSearch.Search;
import org.junit.jupiter.api.Test;

import static advance_search.Dataset.*;


public class PerformanceTest {
    @Test
    public void testPerformance10(){
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataSet10());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");

    }
    @Test
    public void testPerformance20(){
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataSet20());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");
    }
    @Test
    public void testPerformance30(){
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataSet30());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");
    }
    @Test
    public void testPerformance40(){
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataSet40());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");
    }
    @Test
    public void testPerformance50(){
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataSet50());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");
    }

    @Test
    public void testPerformance50words(){
        System.out.println("======================");
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataset50Words());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");
    }
    @Test
    public void testPerformance100words(){
        System.out.println("======================");
        HtmlDatabase db = new HtmlDatabaseInMemory(getHardCodedDataset100Words());
        Scraper sc = new Scraper(db);
        Search search = new Search(sc);

        long start = System.nanoTime();
        search.search("What is java", 100);
        long end = System.nanoTime();

        System.out.println("time: "+ (end-start)/1_000 +" μs");
    }
}
