package com.mnboot.search.BasicSearch;

import com.mnboot.scraper.HtmlDocument;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/**
 * This Database retrieves data from HtmlDatabaseInMemory to organize it such that
 *
 * <ul>
 *     <b>1:</b> Break Title, Body, and URL into split words <br>
 *     <b>2:</b> Use the split words to calculate scores for Title, Body, and URL in a single website <br>
 *     <b>3:</b> store currentdoc as a HtmlDocument doc inside WordFrequencyDB class
 *     so wordScoreInWebsite objects can get docs through WordFrequencyDB class
 * </ul>
*
* */

public class WordFrequencyDB {

    final private HashMap<String, Integer> UrlWordsFrequency;
    final private HashMap<String, Integer> TitleWordsFrequency;
    final private HashMap<String, Integer> BodyWordsFrequency;
    final private HtmlDocument doc;
    private  int finalScore;

    // Initialize Eveyrthing here just that after the constructor you can only either calculate score or get document
    public WordFrequencyDB(HtmlDocument doc){

        // Split every doc into words
        ArrayList<String> UrlSplitedText = SplitUrlIntoText(doc);
        ArrayList<String> TitleSplitedText = SplitTitleIntoText(doc);
        ArrayList<String> BodySplitedText = SplitBodyIntoText(doc);
        //count each word frequency and store current doc into this document
        UrlWordsFrequency = CountFrequencyWords(UrlSplitedText);
        TitleWordsFrequency = CountFrequencyWords(TitleSplitedText);
        BodyWordsFrequency = CountFrequencyWords(BodySplitedText);
        this.doc = doc;


    }


    // Splits the whole URL into words and digits by symbols
    private static ArrayList<String> SplitUrlIntoText(HtmlDocument doc){
        // Declaring AllWords ArrayList that contains split Url by symbols
        ArrayList<String> AllWords = new ArrayList<>();

        // safety check if URL is null
        if(doc.getUrl() != null){
            // assigning text to all Url content
            String text = doc.getUrl();
            // cutting url into words that's letters and digits
            for (String c : text.split("[^\\p{L}\\p{N}]+")) { //O(N)
                String lowercase = c.toLowerCase();
                if(!c.isEmpty()) AllWords.add(lowercase);
            }

            Collections.sort(AllWords);
        }

        return AllWords;
    }
    // Splits the whole Body into words by spaces
    private static ArrayList<String> SplitBodyIntoText(HtmlDocument doc){
        // Declaring AllWords ArrayList that contains split Body by spaces
        ArrayList<String> AllWords = new ArrayList<>();
        // safety check if Body is null
        if (doc.getBody() != null) {
            // assigning text to all Url content
            String text = doc.getBody();
            // cutting url into words seperated by spaces
            for (String c : text.split("[^\\p{L}\\p{N}]+")) { //O(N)
                String lowercase = c.toLowerCase();
                if(!c.isEmpty()) AllWords.add(lowercase);
            }

            Collections.sort(AllWords);
        }

        return AllWords;
    }
    // Splits the whole Title into words by spaces
    private static ArrayList<String> SplitTitleIntoText(HtmlDocument doc){
        // Declaring AllWords ArrayList that contains split Title by spaces
        ArrayList<String> AllWords = new ArrayList<>();
        // safety check if Body is null
        if (doc.getTitle() != null) {
            String text = doc.getTitle();
            // cutting url into words seperated by spaces
            for (String c : text.split("[^\\p{L}\\p{N}]+")) { //O(N)
                String lowercase = c.toLowerCase();
                if(!c.isEmpty()) AllWords.add(lowercase);
            }

            Collections.sort(AllWords);
        }

        return AllWords;
    }
    // A HashMap method to count score on each word, and it is implemented by url, title, and body
   private static HashMap<String, Integer> CountFrequencyWords(ArrayList<String> AllWords){
       HashMap<String, Integer> WordFrequency = new HashMap<>();
       int count = 0;

       // This for loop iterates all AllWords elements to calculate count for each distinct word
       for(int i = 0; i < AllWords.size(); i++){ //O(N)

           // this used because at beginning the word is new so it is incremented by 1
           if(i == 0) count++;
           // here we compare the previous word to current word to decide if increment or not
           else if(AllWords.get(i-1).equals(AllWords.get(i))) count++;

           else{
               // here the whole distinct word is calculated so it adds it to hashmap set count to 1
               // since it is the new word then assign again count to 1
               WordFrequency.put(AllWords.get(i-1), count);
               count = 1;
           }

       }
       // here the last word is added to WordFrequency HashMap
       if (!AllWords.isEmpty()) {
           WordFrequency.put(AllWords.get(AllWords.size()-1), count);
       }

       return WordFrequency;

   }
// This method aims to calulate Score of one website according to search query
    public int CountScore(String query){

        // if count is zero it means that the website has no relation to search query
        // or the website is not scraped well
        if (query == null) return 0;
        // Here it declares count variables for url, title, and body
        int totalUrlCount = 0;
        int totalTitleCount = 0;
        int totalBodyCount = 0;

        for (String rawWord : query.split("[^\\p{L}\\p{N}]+")) {
            if (rawWord.isEmpty()) {
                continue;
            }
            String term = rawWord.toLowerCase();
            totalUrlCount += UrlWordsFrequency.getOrDefault(term, 0);
            totalTitleCount += TitleWordsFrequency.getOrDefault(term, 0);
            totalBodyCount += BodyWordsFrequency.getOrDefault(term, 0);
        }

        finalScore =  (totalUrlCount * 30) + (totalTitleCount * 20) + (totalBodyCount * 10);
        return finalScore;
    }

    public HtmlDocument getDoc() {
        return doc;
    }

    public int getFinalScore() {
        return finalScore;
    }

}
