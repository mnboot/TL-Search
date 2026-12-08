package com.mnboot.search.BasicSearch;

import com.mnboot.scraper.HtmlDocument;

/**
 * This class aims to store the score and doc of current website
 * its goal is to copy the whole dbInstantRetreve elements to StoreDataAndScore
 * to sort it in descending order then declare HtmlDocument List and assign it
 * to StoreDataAndScore elements
 */
public class StoreDataAndScore {

    private int score;
    private HtmlDocument doc;

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public HtmlDocument getDoc() {
        return doc;
    }

    public void setDoc(HtmlDocument doc) {
        this.doc = doc;
    }
}
