package com.mnboot.search.BasicSearch;

import com.mnboot.scraper.HtmlDocument;
import com.mnboot.search.Searchable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class BasicSearch implements Searchable {

    protected ArrayList<WordFrequencyDB> dbInstantRetrive;
    protected ArrayList<StoreDataAndScore> wordScoreInWebsite =  new ArrayList<>();

    public List<StoreDataAndScore> getScoredResults() {
        return List.copyOf(wordScoreInWebsite);
    }

    public BasicSearch(ArrayList<WordFrequencyDB> dbInstantRetrive){
        this.dbInstantRetrive = dbInstantRetrive;
    }
    /**
     *
     * @param query user-inputted search query
     * @param limit the maximum search result
     * @return alldocs in descending order by scores
     */
    @Override
    public List<HtmlDocument> search(String query, int limit) {
        List<HtmlDocument> allDocs = new ArrayList<>();
        if (dbInstantRetrive == null || dbInstantRetrive.isEmpty() || query == null) {
            return allDocs;
        }


        //Initializing wordScoreInWebsite to sort it later on
        for(WordFrequencyDB curRet: dbInstantRetrive){
            int score = curRet.CountScore(query);
            if (score <= 0) continue;
            HtmlDocument doc = curRet.getDoc();

            StoreDataAndScore temp = new StoreDataAndScore();
            temp.setScore(score);
            temp.setDoc(doc);
            wordScoreInWebsite.add(temp);

        }
        //sorting wordScoreInWebsite to create sorted HTMLDocumentrs in one arraylist for printing
        wordScoreInWebsite.sort(Comparator.comparingInt(StoreDataAndScore::getScore).reversed());
        // to make sure that HtmlDocuments amount is equal to limit except if its less than limit
        int maxResults = Math.min(limit, wordScoreInWebsite.size());
        // adding HtmlDocuments in descending order
        for (int i = 0; i < maxResults; i++) {

            allDocs.add(wordScoreInWebsite.get(i).getDoc());
        }

        return allDocs;
    }





}
