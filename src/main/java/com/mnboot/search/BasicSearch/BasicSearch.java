package com.mnboot.search.BasicSearch;


import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.Searchable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class BasicSearch implements Searchable {

    private Scraper scraper;
    protected ArrayList<WordFrequencyDB> dbInstantRetrive = new ArrayList<>();

    public BasicSearch(Scraper scraper) {
        this.scraper = scraper;
    }
    /**
     *
     * @param query user-inputted search query
     * @param limit the maximum search result
     * @return alldocs in descending order by scores
     */
    @Override
    public List<HtmlDocument> search(String query, int limit) {
        dbInstantRetrive.clear();
        List<HtmlDocument> scrapedDocs = scraper.getHtmlDb().getAll();
        //Initializing allDocs to dbInstantRetrive for fast retrieve
        for(HtmlDocument curDoc: scrapedDocs){
            if(curDoc != null){
                WordFrequencyDB entry = new WordFrequencyDB(curDoc);
                int score = entry.CountScore(query); // modifies entry.finalScore directly
                if (score > 0) {
                    dbInstantRetrive.add(entry);
                }
            }
        }

        // Sort dbInstantRetrive in descending order by finalScore
        dbInstantRetrive.sort(Comparator.comparingInt(WordFrequencyDB::getFinalScore).reversed());
        List<HtmlDocument> allDocs = new ArrayList<>();

        if(dbInstantRetrive.size() < limit) limit = dbInstantRetrive.size();
        while (dbInstantRetrive.size() > limit) {
            dbInstantRetrive.remove(dbInstantRetrive.size() - 1);
        }
        for (int i = 0; i < limit; i++) {
            allDocs.add(dbInstantRetrive.get(i).getDoc());
        }


        return allDocs;
    }

    public void setScraper(Scraper scraper){
        this.scraper = scraper;
    }

    public ArrayList<WordFrequencyDB> getDbInstantRetrive() {
        return dbInstantRetrive;
    }



}
