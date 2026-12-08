package com.mnboot.search.AdvanceSearch;

import com.mnboot.scraper.HtmlDocument;
import com.mnboot.scraper.Scraper;
import com.mnboot.search.Searchable;

import java.util.*;

/**
 * TF-IDF + cosine similarity search engine over the documents (URL, title, body) held by the {@link Scraper}.
 *
 * <h2>Letters used in every complexity note</h2>
 * <ul>
 *   <li><b>N</b> = number of all documents in the database</li>
 *   <li><b>M</b> = total number of words in all documents together</li>
 *   <li><b>S</b> = number of words in the user's search query</li>
 * </ul>
 * HashMap/HashSet operations are assumed to be O(1) on average.
 *
 * <h2>Overall complexity of {@link #search(String, int)}</h2>
 * <pre>
 * Time : O(M^2 + S*M)   (the query is short, so in practice: O(M^2))
 * Space: O(N + M)
 * </pre>
 * The slowest part is {@link #calculateIDF(String)}: it reads <i>all</i> words of the database (M)
 * and it is called once for <i>every</i> word of <i>every</i> document (up to M times), so M * M.
 */
public final class Search implements Searchable {
    private Scraper scraper;
    private List<HtmlDocument> DbList = List.of();


    /**
     * Reloads the documents from the scraper database.
     * <br/>
     * Time: O(N) (one reference per document) <br/>
     * Space: O(N)
     */
    public void updateDB(){
        DbList = scraper.getHtmlDb().getAll(); // O(N)
    }

    /**
     * Time: O(N) (because of {@link #updateDB()}) <br/>
     * Space: O(N)
     */
    public Search(Scraper scraper){
        this.scraper = scraper;
        updateDB();
    }



    /**
     * convert string in List of words lowercased and removes unnecessary punctuations
     * <br/>
     * Example: <br/>
     * {@code
     *      String text = """
     *      Hello,
     *      World and hi!!!
     *      """;
     *      tokenize(text); // ["hello", "world", "and", "hi"], no white, all lowercase, and no punchuations
     * }
     * <br/>
     * <b>Time: O(size of the text)</b>: lowercase, replace and split each read the text once
     * (at most O(M) when the text is the biggest document). <br/>
     * <b>Space: O(size of the text)</b>
     * @param text text to tokenized
     * @return list of words from the {@code text} without punctuations
     *
     */
    private static List<String> tokenize(String text){

        return List.of(text.toLowerCase(Locale.ROOT) // use universal lowercase (fun fact: in Turkish, letter I is lowercased ı, not i)  -- one pass
                .replaceAll("[^\\p{L}\\p{N}]", " ") // replace non-Letter/non-Number to " " -- one pass
                .split("\\s+")); // convert white space into elements (type: String[]) -- one pass
    }

    /**
     * calculate Term Frequency (TF)<br/>
     * that is: how many times did a word appeared in the text divided by the words
     * used for counting
     * <br/>
     * <b>Time: O(words in the text)</b> (at most O(M)): the stream checks every word once. <br/>
     * <b>Space: O(1)</b>
     * @param term a single word
     * @param text a List of words; usually a sentence from {@link #tokenize}
     * @return the {@code term} score: higher means the word is used a lot, lower means the word rarely in the text
     */
    private double calculateTF(String term, List<String> text){

        long frequency = text.stream()
                .filter(term::equals)
                .count(); // one pass over the text
        return (double) frequency / text.size();
    }

    /**
     * Calculate Inverse Document Frequency (IDF)<br/>
     * it devalues words that seen a lot in documents
     * <br/>
     * <b>Time: O(M)</b>: it goes through all N documents, tokenizes the url, title and body of each one
     * and searches the term in them, so it reads every word in the database once. <br/>
     * <b>Space: O(M)</b> in the worst case (one document is tokenized at a time, then thrown away).
     * @param term a word to compare entire database
     * @return the {@code term} score: higher means the word is rare and, thus, likely important, lower means it is a common word and, thus, redundant
     */
    private double calculateIDF(
            String term) {

        // N documents, but all together M words are read -> O(M)
        long documentFrequency = DbList.stream()
                .filter(document ->
                        tokenize(document.getUrl()).contains(term)
                                || tokenize(document.getTitle()).contains(term)
                                || tokenize(document.getBody()).contains(term)
                ).count();


        return Math.log((1.0 + DbList.size()) / (1.0 + documentFrequency) ) + 1.0; // O(1)
    }

    /**
     calculate TFIDF of one document, this makes document easy to analyze.<br/>
     same as {@link #calculateQueryVector} but int calculate documents instead of user input
     <br/>
     <b>Time: O(M^2) worst case for one document</b>: for each word of the document (at most M words)
     it calls TF (small) and IDF (O(M)). <br/>
     Important: a document only has its own words, so when this method runs for all N documents,
     the total is still only O(M^2), not N * M^2. <br/>
     <b>Space: O(words of the document)</b> (at most O(M))

     @param document document to get score vector
     @return Hashmap of score vector of one document (word as key and number as value)
     */
    private Map<String, Double> calculateDocumentVector(
            HtmlDocument document
    ) {

        // get all words from one document -- O(words of the document)
        List<String> urlTerms = tokenize(document.getUrl());
        List<String> titleTerms = tokenize(document.getTitle());
        List<String> bodyTerms = tokenize(document.getBody());

        // put all words into vocabulary hash set -- O(words of the document)
        Set<String> vocabulary = new HashSet<>();
        vocabulary.addAll(urlTerms);
        vocabulary.addAll(titleTerms);
        vocabulary.addAll(bodyTerms);

        //calculate vector score
        Map<String, Double> vector = new HashMap<>();
        for (String term : vocabulary) { // each word of the document: cost O(M) because of IDF
            //get all TF from the document -- small
            double weightedTF =
                    HtmlDocument.URL_SCORE * calculateTF(term, urlTerms)
                            + HtmlDocument.TITLE_SCORE * calculateTF(term, titleTerms)
                            + HtmlDocument.BODY_SCORE * calculateTF(term, bodyTerms);
            // get all idf from ALL DOCUMENTS -- O(M)
            double idf = calculateIDF(term);

            vector.put(term, weightedTF * idf); // O(1)
        }

        return vector; // total for one document: (its words) * M, at most O(M^2)
    }

    /**
     calculate TFIDF user search term to be comparable by cosineSimilarity
     same as {@link #calculateDocumentVector} but int calculate user input instead of documents
     <br/>
     <b>Time: O(S * M)</b>: for each of the S query words, IDF reads the whole database (M). <br/>
     <b>Space: O(S)</b>
     @param query user-inputted search query
     @return Hashmap of score vector of user query (word as key and number as value)
     */
    private Map<String, Double> calculateQueryVector(String query) {

        List<String> queryTerms = tokenize(query); // O(S)

        Map<String, Double> vector = new HashMap<>();

        for (String term : new HashSet<>(queryTerms)) { // at most S iterations

            double tf = calculateTF(term, queryTerms); // O(S)
            double idf = calculateIDF(term);           // O(M)

            vector.put(
                    term,
                    tf * idf
            );
        }

        return vector; // total: O(S * M)
    }

    /**
     * compare to vectors for similarity to get score
     * <br/>
     * <b>Time: O(S + words of the document)</b>: one pass over each vector, and one pass over the query
     * words with O(1) lookups. Cheap compared to building the vectors. <br/>
     * <b>Space: O(1)</b>
     * @param queryVector user inputted vector. usually get it from {@link #calculateQueryVector}
     * @param documentVector user document vector. usually get it from {@link #calculateDocumentVector}
     * @return score that ranges [0.0, 1.0]. the bigger the number means more it matches with user input
     */
    private static double cosineSimilarity(
            Map<String, Double> queryVector,
            Map<String, Double> documentVector
    ) {


        double queryMagnitude = 0.0; // queryMagnitude will equal to sqrt(a^2+b^2+c^2...) where abc... are score of each token in query
        double documentMagnitude = 0.0; // documentMagnitude will equal to sqrt(a^2+b^2+c^2...) where abc... are score of each token in document

        double dotProduct = 0.0; // sum of multiple

        for (double value : queryVector.values()) { // O(S)
            queryMagnitude += value * value; // square of sums: query a^2 + b^2 + c^2 ...
        }

        for (double value : documentVector.values()) { // O(words of the document)
            documentMagnitude += value * value; // square of sums: query a^2 + b^2 + c^2 ...
        }

        for (String term : queryVector.keySet()) { // O(S), each lookup is O(1)
            dotProduct += queryVector.get(term)
                    * documentVector.getOrDefault(term, 0.0);
        }

        double denominator =
                Math.sqrt(queryMagnitude)
                        * Math.sqrt(documentMagnitude);

        return (denominator != 0.0) ? (dotProduct / denominator) : 0.0;
    }


    /**
     * start search then rank
     * <br/>
     * <b>Time complexity</b>
     * <pre>
     * updateDB()                         O(N)
     * calculateQueryVector()             O(S * M)
     * loop over all N documents:
     *   calculateDocumentVector()        O(M^2) for all documents together   &lt;- slowest part
     *   cosineSimilarity()               O(N * S + M) for all documents together
     *   queue offer / poll               O(N log N) for all documents together (at most)
     *
     * Total: O(M^2 + S * M)  ->  O(M^2) because the query (S) is short
     * </pre>
     * <b>Space complexity: O(N + M)</b>: the {@code scores} map has one entry per document (N),
     * and the vector of one document at a time is at most M (then thrown away).
     * @param query user-inputted search query
     * @param limit the maximum search result
     * @return PriorityQueue of sorted descendingly (biggest score is first, lowest score is last)
     */
    public List<HtmlDocument> search(String query, int limit) {
        updateDB(); // O(N)

        Map<HtmlDocument, Double> scores = new HashMap<>();

        PriorityQueue<HtmlDocument> queue = new PriorityQueue<>(
                Comparator.comparingDouble(scores::get)
        );

        if (query == null || query.isBlank() || limit <= 0 ||
                DbList == null || DbList.isEmpty()) {
            return List.of(); // O(1)
        }

        Map<String, Double> queryVector =
                calculateQueryVector(query); // O(S * M)

        for (HtmlDocument document : DbList) { // N iterations
            Map<String, Double> documentVector =
                    calculateDocumentVector(document); // all documents together: O(M^2)  <- slowest part

            double score = cosineSimilarity(queryVector, documentVector); // small

            if (score > 0) {
                scores.put(document, score); // O(1)
                queue.offer(document); // enqueue: O(log N) at most

                if (queue.size() > limit) {
                    queue.poll(); // dequeue: O(log N) at most
                }
            }
        }

        return queue.stream().toList().reversed(); // total complicity
    }
<<<<<<< HEAD

    public void setScraper(Scraper scraper) {
        this.scraper = scraper;
        updateDB();
    }
=======
>>>>>>> e63de75 (Modified basicSearch to be very fast)
}