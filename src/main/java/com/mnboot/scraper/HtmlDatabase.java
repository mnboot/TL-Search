package com.mnboot.scraper;

import java.util.List;

/**
 * HTML Database skeleton that stores HTML Documents as {@code HtmlDocument} data class
 * @see HtmlDocument
 * @see HtmlDatabaseInMemory
 */
public interface HtmlDatabase {
    //TODO: add CRUD operations

    /**
     * gets all documents in a database
     * @return List of all documents
     */
    public List<HtmlDocument> getAll();

    /**
     * insert document into Database
     * @param doc HTML document to be inserted
     * @return {@code true} if the operation is successful, false otherwise
     */
    boolean insert(HtmlDocument doc);

    /**
     * insert all document into Database
     * @param docs All HTML documents to be inserted
     * @return {@code true} if the operation is successful, false otherwise
     */
    boolean insertAll(HtmlDocument ...docs);


}
