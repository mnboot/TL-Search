package com.mnboot.search.BasicSearch;

import com.mnboot.scraper.HtmlDocument;

import java.util.List;

/**
 * printing all websites
 */
public class Print {


    public static void PrintAllDatas(List<StoreDataAndScore> allData, boolean fortest){

        if (allData == null) {
            return;
        }
        if(fortest){
            for (StoreDataAndScore item : allData) {
                HtmlDocument doc = item.getDoc();
                System.out.println("Score : " + item.getScore());
                System.out.println("URL   : " + (doc.getUrl() != null ? doc.getUrl() : ""));
                System.out.println("Title : \"" + (doc.getTitle() != null ? doc.getTitle() : "") + "\"");
                System.out.println("Body  : \"" + previewBody(doc.getBody(), 20) + "\"");
                System.out.println("--------------------------------------------------");
            }
        }
        else{
            for (StoreDataAndScore item : allData) {
                HtmlDocument doc = item.getDoc();
                System.out.println("URL   : " + (doc.getUrl() != null ? doc.getUrl() : ""));
                System.out.println("Title : \"" + (doc.getTitle() != null ? doc.getTitle() : "") + "\"");
                System.out.println("Body  : \"" + previewBody(doc.getBody(), 20) + "\"");
                System.out.println("--------------------------------------------------");
            }
        }

    }

    private static String previewBody(String body, int maxWords) {
        if (body == null || body.isBlank()) {
            return "...";
        }
        String[] words = body.trim().split("\\s+");
        int count = Math.min(maxWords, words.length);
        String snippet = String.join(" ", java.util.Arrays.copyOfRange(words, 0, count));
        return snippet + "...";


    }


}
