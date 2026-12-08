package com.mnboot.TUI;

import com.mnboot.scraper.HtmlDatabase;
import com.mnboot.scraper.HtmlDatabaseInMemory;
import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.AdvanceSearch.Search;
import com.mnboot.search.BasicSearch.BasicSearch;
import com.mnboot.search.BasicSearch.Print;
import com.mnboot.search.BasicSearch.WordFrequencyDB;
import com.mnboot.search.Searchable;

import java.util.*;

public class TUI extends AbstractTUI{

    private final HtmlDatabase db = new HtmlDatabaseInMemory();
    private final Scraper scraper = new Scraper(db);
    private final Searchable search = new Search(scraper);
    private final int MAXIMUM_QUERY_RESULT = 10;
    private final ArrayList<WordFrequencyDB> dbInstantRetrive = new ArrayList<>();



    final static int MAXIMUM_BODY_LIMIT = 75;
    private static String limitText(String text){
        if(text.length() > MAXIMUM_BODY_LIMIT){
            return text.substring(0, MAXIMUM_BODY_LIMIT) + "...";
        }
        return text;
    }
    public static void printAllWeb(List<HtmlDocument> searchResult){
        for (int i = 0; i < searchResult.size(); i++) {
            System.out.println(i+1 + ": ");
            System.out.println("---------------------");
            System.out.println("URL:   "+ searchResult.get(i).getUrl());
            System.out.println("Title: "+ searchResult.get(i).getTitle());
            System.out.println("Body:  "+ limitText(searchResult.get(i).getBody()));
            System.out.println("--------------------");
        }
    }

    private static final String GREETING = """
             _       __     __                             __           ________       _____                      __ \s
            | |     / /__  / /________  ____ ___  ___     / /_____     /_  __/ /      / ___/___  ____ ___________/ /_\s
            | | /| / / _ \\/ / ___/ __ \\/ __ `__ \\/ _ \\   / __/ __ \\     / / / /       \\__ \\/ _ \\/ __ `/ ___/ ___/ __ \\
            | |/ |/ /  __/ / /__/ /_/ / / / / / /  __/  / /_/ /_/ /    / / / /___    ___/ /  __/ /_/ / /  / /__/ / / /
            |__/|__/\\___/_/\\___/\\____/_/ /_/ /_/\\___/   \\__/\\____/    /_/ /_____/   /____/\\___/\\__,_/_/   \\___/_/ /_/\s
            
            """;

    /**
     * entry point, welcome user and gives option to either use Scraper or Search
     */
    @Override
    @SuppressWarnings("InfiniteLoopStatement") // my IDE complains about infinite loops
    public void start() {
        System.out.println(GREETING);
        while (true) {
            System.out.println("Choose 1 for scraping. 2 for searching");
            int userOption = getInputStart();
            if (userOption == -1) {
                System.err.println("Error: Numbers only");
            } else {
                switch (userOption) {
                    case 1 -> scraper();
                    case 2 -> decideWhichSearch();
                    default -> System.err.println("Error: no option for input " + userOption);
                }
            }
        }
    }

    /**
     * get user input. Use it only on {@code start()} method
     * @see
     * @return input integer. -1 if user entered String
     */
    private int getInputStart(){
        System.out.print("=> ");
        String option = IO.readln();
        try {
            return Integer.parseInt(option);
        } catch (NumberFormatException nfe){
            return -1;
        }

    }

    /**
     * TUI for Scraper
     */
    @Override
    protected void scraper() {
        while (true){
            System.out.println("Enter website URL to scrape (or -1 to Exit)");
            System.out.print("=>");
            String userInputtedURL = IO.readln();

            if(userInputtedURL.equals("-1"))
                break;

<<<<<<< HEAD
            try {
                // This fetches the page and stores it in the in-memory database
                HtmlDocument document = scraper.getHtmlFromURL(userInputtedURL);

                if (document != null) {
                    System.out.println("\n========================================");
                    System.out.println("       STORED IN PROGRAM MEMORY         ");
                    System.out.println("========================================");
                    System.out.println("URL   : " + document.getUrl());
                    System.out.println("Head  : " + document.getTitle());
                    System.out.println("Body  : " + document.getBody());
                    System.out.println("========================================\n");
                }
            } catch (Throwable e) {
                e.printStackTrace();
=======

            if (document != null) {
                dbInstantRetrive.add(new WordFrequencyDB(document));
                System.out.println("\n========================================");
                System.out.println("       STORED IN PROGRAM MEMORY         ");
                System.out.println("========================================");
                System.out.println("URL   : " + document.getUrl());
                System.out.println("Head  : " + document.getTitle());
                System.out.println("Body  : " + document.getBody());
                System.out.println("========================================\n");
>>>>>>> e63de75 (Modified basicSearch to be very fast)
            }
        }
    }


    /**
     * TUI for Search
     */
    @Override
    protected void searching() {
        String input;
        do {
            System.out.println("Enter URL (-1 for exit)");
            System.out.print("=>");
            input = IO.readln();
            if(!Objects.equals(input, "-1")){
                System.out.println("Searching for \"" + input + "\"");
                List<HtmlDocument> result = search.search(input, MAXIMUM_BODY_LIMIT);
                printAllWeb(result);
            }
        }while (!Objects.equals(input, "-1"));


    }



    /*@Override
    protected void search(){

     */



    protected String safetyChoiceChcek(String ch){
        if(!ch.equals("1") && !ch.equals("2"))
            return "unvalid choice";
        else
            return ch;
    }

    protected void decideWhichSearch(){
        System.out.print("Which search algorithim would you like to use?: ");
        System.out.println("1: Basic Search");
        System.out.println("2: Advance Search");

        String ch = IO.readln();
        String checked = safetyChoiceChcek(ch);

        if(checked.equals("unvalid choice"))
            return;
        if(checked.equals("1")) BasicSearch();
        else AdvanceSearch();
    }

    /**
     * this search aims for high speed search but less acurate than Advance Search
     */
    protected void BasicSearch() {

        System.out.print("Search for the term: ");
        String word = IO.readln();
        long startTime = System.nanoTime();

        BasicSearch search = new BasicSearch(dbInstantRetrive);
        List<HtmlDocument> allDocs = search.search(word,MAXIMUM_QUERY_RESULT);
        Print.PrintAllDatas(search.getScoredResults(), false);

        long endTime = System.nanoTime();
        long elapsedNanos = endTime - startTime;
        double elapsedMillis = elapsedNanos / 1_000_000.0;

        System.out.println("Time: " + elapsedNanos + " ns (" + elapsedMillis + " ms)");



    }

    protected void AdvanceSearch() {
        System.out.print("Search for the term: ");
        String word = IO.readln();
        long startTime = System.nanoTime();

        if (search instanceof Search advanceSearch) {
            advanceSearch.updateDB();
        }

        List<HtmlDocument> result = search.search(word, MAXIMUM_QUERY_RESULT);
        printAllWeb(result);

        long endTime = System.nanoTime();
        long elapsedNanos = endTime - startTime;
        double elapsedMillis = elapsedNanos / 1_000_000.0;

        System.out.println("Time: " + elapsedNanos + " ns (" + elapsedMillis + " ms)");
    }
    /**
     * TUI for Search
     */
    /*@Override
    protected void search() {

        System.out.print("Search for the term: ");
        String word = IO.readln();

        // Let Ranking handle gathering and scoring all documents from the scraper instance
        ArrayList<StoreDataAndScore> results = Ranking.StoreDataAndScore(scraper.getHtmlDb(), word);

        if (results != null && !results.isEmpty()) {
            // Sort the results in-place using QuickSort (descending order by score)
            Ranking.quickSort(results, 0, results.size() - 1);

            // Print the ranked results to the console
            Ranking.PrintALlDatas(results);
        } else {
            System.out.println("No results found for: " + word);
        }

    }
     */
}
