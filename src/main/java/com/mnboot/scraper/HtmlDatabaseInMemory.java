package com.mnboot.scraper;


import java.util.ArrayList;
import java.util.List;

/**
 * Class that implements {@code HtmlDatabase} using {@code ArrayList<Document>} as storing
 *
 * @see com.mnboot.scraper.HtmlDatabase
 */
public class HtmlDatabaseInMemory implements HtmlDatabase{
    private final ArrayList<HtmlDocument> arrDb;
    public HtmlDatabaseInMemory(){
        arrDb = new ArrayList<>();
    }
    public HtmlDatabaseInMemory(ArrayList<HtmlDocument> list){
        arrDb = list;
    }
    /**
     * gets all documents in a database
     *
     * @return List of all documents
     */
    @Override
    public List<HtmlDocument> getAll() {
        //Lists are unmodifiable so no need to clone
        return arrDb;
    }

    /**
     * insert document into Database
     *
     * @param doc HTML document to be inserted
     * @return always returns {@code true}
     */
    @Override
    public boolean insert(HtmlDocument doc) {
        arrDb.add(doc);
        return true; //ArrayList always works :D
    }

    /**
     * insert all document into Database
     *
     * @param docs All HTML documents to be inserted
     * @return {@code true} if the operation is successful, false otherwise
     */
    @Override
    public boolean insertAll(HtmlDocument... docs) {
        for (HtmlDocument doc: docs) {
            insert(doc);
        }
        return true;
    }

}
