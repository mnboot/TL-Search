package com.mnboot.search.BasicSearch;

import com.mnboot.scraper.HtmlDocument;

import java.util.Arrays;
import java.util.List;

/**
 - Printing all matched websites from WordFrequencyDB entries.
 */
public class Print {

    public static void PrintAllDatas(List<WordFrequencyDB> allData, boolean forTest) {
        if (allData == null) {
            return;
        }

        for (WordFrequencyDB item : allData) {
            if (item == null) {
                continue;
            }
            HtmlDocument doc = item.getDoc();
            if (doc == null) {
                continue;
            }

            if (forTest) {
                System.out.println("Score : " + item.getFinalScore());
            }
            System.out.println("URL   : " + (doc.getUrl() != null ? doc.getUrl() : ""));
            System.out.println("Title : \"" + (doc.getTitle() != null ? doc.getTitle() : "") + "\"");
            System.out.println("Body  : \"" + previewBody(doc.getBody(), 20) + "\"");
            System.out.println("--------------------------------------------------");
        }
    }

    private static String previewBody(String body, int maxWords) {
        if (body == null || body.isBlank()) {
            return "...";
        }
        String[] words = body.trim().split("\\s+");
        int count = Math.min(maxWords, words.length);
        String snippet = String.join(" ", Arrays.copyOfRange(words, 0, count));
        return snippet + "...";
    }
}

