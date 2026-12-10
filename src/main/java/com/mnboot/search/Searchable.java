package com.mnboot.search;

import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;

import java.util.List;

public interface Searchable {
    /**
     * start search then rank
     * @param query user-inputted search query
     * @param limit the maximum search result
     * @return PriorityQueue of sorted descendingly (biggest score is first, lowest score is last)
     */
    List<HtmlDocument> search(String query, int limit);

    void setScraper(Scraper sc);

}
