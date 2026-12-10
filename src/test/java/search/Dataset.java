package search;

import com.mnboot.scraper.HtmlDocument;

import java.util.ArrayList;
import java.util.List;

public class Dataset {
    public static ArrayList<HtmlDocument> getHardCodedDataSet10(){

        ArrayList<HtmlDocument> documents = new ArrayList<>(List.of(
                new HtmlDocument(
                        "https://www.example.com",
                        "Example Domain",
                        "Example Domain This domain is for illustrative examples."
                ),
                new HtmlDocument(
                        "http://example.com/about",
                        "About Us",
                        "Learn more about our company and services."
                ),
                new HtmlDocument(
                        "https://www.github.com/features?tab=overview",
                        "GitHub Features",
                        "GitHub provides tools for collaboration and development."
                ),
                new HtmlDocument(
                        "https://stackoverflow.com/questions/123#answer-456",
                        "Java Programming Questions",
                        "Find answers to common Java programming problems."
                ),
                new HtmlDocument(
                        "http://www.wikipedia.org/wiki/Java",
                        "Java - Wikipedia",
                        "Java is a high-level programming language."
                ),
                new HtmlDocument(
                        "https://docs.oracle.com/javase/tutorial/",
                        "Java Tutorials",
                        "Learn Java programming fundamentals and advanced concepts."
                ),
                new HtmlDocument(
                        "https://www.google.com/search?q=java",
                        "Google Search - Java",
                        "Results related to Java programming."
                ),
                new HtmlDocument(
                        "https://developer.mozilla.org/en-US/docs/Web/JavaScript",
                        "JavaScript Guide",
                        "JavaScript is a programming language used for web development."
                ),
                new HtmlDocument(
                        "https://www.baeldung.com/java-streams",
                        "Java Streams",
                        "Learn how to process collections using Java streams."
                ),
                new HtmlDocument(
                        "https://www.oracle.com/java/",
                        "Oracle Java",
                        "Explore Java technologies and development tools."
                )
        ));

        return documents;
    }


    public static ArrayList<HtmlDocument> getHardCodedDataSet20() {

        // Start with the original 10 documents
        ArrayList<HtmlDocument> documents = getHardCodedDataSet10();

        documents.addAll(List.of(
                new HtmlDocument(
                        "https://www.geeksforgeeks.org/binary-search-tree-data-structure/",
                        "Binary Search Tree - Data Structure",
                        "A binary search tree is a data structure where each node has at most two children. Searching in a binary search tree takes O(log n) on average."
                ),
                new HtmlDocument(
                        "https://en.wikipedia.org/wiki/Hash_table",
                        "Hash Table - Wikipedia",
                        "A hash table maps keys to values using a hash function. Hash tables provide fast average-case lookup."
                ),
                new HtmlDocument(
                        "https://www.programiz.com/dsa/heap-data-structure",
                        "Heap Data Structure",
                        "A heap is a complete binary tree used to implement priority queues. Java provides PriorityQueue, which is backed by a heap."
                ),
                new HtmlDocument(
                        "https://www.python.org/about/gettingstarted/",
                        "Python Getting Started",
                        "Python is a programming language that lets you work quickly and integrate systems effectively."
                ),
                new HtmlDocument(
                        "https://www.coffeereview.com/java-beans-guide",
                        "Java Coffee Beans Guide",
                        "Java coffee is grown on the island of Java in Indonesia. Java beans are known for their rich, earthy flavor."
                ),
                new HtmlDocument(
                        "http://localhost:8080/search?q=algorithms",
                        "Search Algorithms Overview",
                        "Linear search, binary search, and interpolation search are common search algorithms. Binary search requires a sorted array."
                ),
                new HtmlDocument(
                        "https://www.khanacademy.org/computing/computer-science/algorithms",
                        "Algorithms | Computer Science",
                        "Learn sorting algorithms, graph algorithms, and how to analyze algorithm running time."
                ),
                new HtmlDocument(
                        "https://www.w3schools.com/java/java_arraylist.asp",
                        "Java ArrayList",
                        "The ArrayList class is a resizable array in Java. Java ArrayList allows you to add and remove elements dynamically."
                ),
                new HtmlDocument(
                        "https://www.example.org/inverted-index",
                        "Inverted Index Explained",
                        "An inverted index maps each word to the list of documents containing it. Search engines use an inverted index for fast keyword lookup."
                ),
                new HtmlDocument(
                        "https://www.example.org/EMPTY-TOPIC",
                        "Unrelated Page",
                        "This page talks about gardening, cooking, and travel with no technical content."
                )
        ));

        return documents;
    }
    public static ArrayList<HtmlDocument> getHardCodedDataSet30() {

        ArrayList<HtmlDocument> documents = getHardCodedDataSet20();

        documents.addAll(List.of(
                new HtmlDocument(
                        "https://www.geeksforgeeks.org/graph-data-structure-and-algorithms/",
                        "Graph Data Structure and Algorithms",
                        "A graph consists of vertices and edges. Graphs can be stored as an adjacency list or an adjacency matrix."
                ),
                new HtmlDocument(
                        "https://www.programiz.com/dsa/quick-sort",
                        "Quick Sort Algorithm",
                        "Quick sort is a divide and conquer sorting algorithm that picks a pivot and partitions the array around it."
                ),
                new HtmlDocument(
                        "https://en.wikipedia.org/wiki/Linked_list",
                        "Linked List - Wikipedia",
                        "A linked list is a linear data structure where each node points to the next node. Linked lists allow fast insertion and deletion."
                ),
                new HtmlDocument(
                        "https://www.tutorialspoint.com/data_structures_algorithms/stack_algorithm.htm",
                        "Stack Data Structure",
                        "A stack follows the last in first out principle. Push adds an element and pop removes the top element."
                ),
                new HtmlDocument(
                        "https://en.wikipedia.org/wiki/Trie",
                        "Trie - Wikipedia",
                        "A trie is a tree used for storing strings. Tries support fast prefix search and autocomplete."
                ),
                new HtmlDocument(
                        "https://en.wikipedia.org/wiki/Tf%E2%80%93idf",
                        "TF-IDF - Wikipedia",
                        "TF-IDF measures how important a word is to a document in a collection. Term frequency counts occurrences, while inverse document frequency reduces the weight of common words."
                ),
                new HtmlDocument(
                        "https://en.wikipedia.org/wiki/PageRank",
                        "PageRank Algorithm",
                        "PageRank ranks web pages by the number and quality of links pointing to them. It was developed for the Google search engine."
                ),
                new HtmlDocument(
                        "https://www.example.org/web-crawler",
                        "How Web Crawlers Work",
                        "A web crawler visits web pages, extracts links, and adds new URLs to a queue. Crawlers collect documents for search engines to index."
                ),
                new HtmlDocument(
                        "https://www.bigocheatsheet.com/",
                        "Big-O Cheat Sheet",
                        "Big O notation describes algorithm time and space complexity. Common complexities include O(1), O(log n), O(n), and O(n log n)."
                ),
                new HtmlDocument(
                        "https://www.nationalgeographic.com/animals/reptiles/python",
                        "Python Snake Facts",
                        "The python is a large non-venomous snake found in Africa and Asia. Pythons kill prey by constriction."
                )
        ));

        return documents;
    }

    public static ArrayList<HtmlDocument> getHardCodedDataSet40() {

        ArrayList<HtmlDocument> documents = getHardCodedDataSet30();

        documents.addAll(List.of(
                new HtmlDocument(
                        "https://www.geeksforgeeks.org/merge-sort/",
                        "Merge Sort Algorithm",
                        "Merge sort divides the array into halves, sorts each half, and merges them. Merge sort runs in O(n log n) time in all cases."
                ),
                new HtmlDocument(
                        "https://www.baeldung.com/java-hashmap",
                        "Java HashMap",
                        "HashMap is a Java class that stores key value pairs using a hash table. Java HashMap offers constant time get and put on average."
                ),
                new HtmlDocument(
                        "https://www.geeksforgeeks.org/dijkstras-shortest-path-algorithm/",
                        "Dijkstra's Shortest Path Algorithm",
                        "Dijkstra's algorithm finds the shortest path from a source vertex to all other vertices in a weighted graph using a priority queue."
                ),
                new HtmlDocument(
                        "https://www.programiz.com/dsa/avl-tree",
                        "AVL Tree",
                        "An AVL tree is a self-balancing binary search tree. It uses rotations to keep search, insert, and delete at O(log n)."
                ),
                new HtmlDocument(
                        "https://www.geeksforgeeks.org/kmp-algorithm-for-pattern-searching/",
                        "KMP Pattern Searching",
                        "The KMP algorithm searches for a pattern in a text in linear time by avoiding repeated comparisons."
                ),
                new HtmlDocument(
                        "https://spring.io/projects/spring-boot",
                        "Spring Boot",
                        "Spring Boot makes it easy to create stand-alone Java applications. It simplifies configuration for Java web development."
                ),
                new HtmlDocument(
                        "https://www.javatpoint.com/java-collections",
                        "Java Collections Framework",
                        "The Java Collections Framework provides classes such as ArrayList, LinkedList, HashSet, and HashMap for storing groups of objects."
                ),
                new HtmlDocument(
                        "https://www.w3schools.com/js/",
                        "JavaScript Tutorial",
                        "JavaScript is the programming language of the web. This tutorial covers JavaScript variables, functions, and events."
                ),
                new HtmlDocument(
                        "https://www.example.net/dynamic-programming",
                        "Dynamic Programming Basics",
                        "Dynamic programming solves problems by breaking them into overlapping subproblems and storing the results to avoid recomputation."
                ),
                new HtmlDocument(
                        "https://www.example.net/short",
                        "Hi",
                        "Hello."
                )
        ));

        return documents;
    }

    public static ArrayList<HtmlDocument> getHardCodedDataSet50() {

        ArrayList<HtmlDocument> documents = getHardCodedDataSet40();

        documents.addAll(List.of(
                new HtmlDocument(
                        "https://www.example.com/graph-traversal",
                        "BFS and DFS Graph Traversal",
                        "Breadth first search uses a queue to visit vertices level by level. Depth first search uses a stack or recursion to explore each branch fully."
                ),
                new HtmlDocument(
                        "https://www.baeldung.com/java-binary-search",
                        "Binary Search in Java",
                        "Binary search in Java can be implemented iteratively or recursively. The Arrays.binarySearch method works on sorted arrays."
                ),
                new HtmlDocument(
                        "https://www.example.net/java-vs-javascript",
                        "Java vs JavaScript",
                        "Java and JavaScript are different languages despite similar names. Java is compiled and strongly typed, while JavaScript runs in the browser."
                ),
                new HtmlDocument(
                        "https://lucene.apache.org/",
                        "Apache Lucene",
                        "Apache Lucene is a high-performance full-text search library written in Java. It builds an inverted index for fast document retrieval."
                ),
                new HtmlDocument(
                        "https://www.geeksforgeeks.org/sorting-algorithms/",
                        "Sorting Algorithms Comparison",
                        "Bubble sort, insertion sort, merge sort, and quick sort differ in time complexity, stability, and memory use."
                ),
                new HtmlDocument(
                        "https://www.programiz.com/dsa/queue",
                        "Queue Data Structure",
                        "A queue follows the first in first out principle. Enqueue adds an element at the rear and dequeue removes from the front."
                ),
                new HtmlDocument(
                        "https://www.baeldung.com/java-string",
                        "Java String Handling",
                        "A Java String is immutable. Common operations include substring, split, contains, and toLowerCase."
                ),
                new HtmlDocument(
                        "https://www.example.net/recursion",
                        "Understanding Recursion",
                        "Recursion is when a function calls itself. Every recursive function needs a base case to stop the calls."
                ),
                new HtmlDocument(
                        "https://www.example.org/search-engine-basics",
                        "How Search Engines Work",
                        "A search engine crawls pages, builds an index, and ranks results for each query. Ranking uses signals such as keyword frequency, title matches, and links."
                ),
                new HtmlDocument(
                        "https://www.example.org/java-streams-note",
                        "Java Streams",
                        "A short note about Java streams."
                )
        ));

        return documents;
    }


    public static ArrayList<HtmlDocument> getHardCodedDataset50Words() {

        ArrayList<HtmlDocument> documents = new ArrayList<>(List.of(
                new HtmlDocument(
                        "https://www.example.com/binary-search-tree",
                        "Binary Search Tree",
                        "A binary search tree is a data structure that stores keys in sorted order. Each node has a left child with a smaller key and a right child with a larger key. Searching, inserting, and deleting take O(log n) time on average, but a skewed tree degrades badly to O(n)."
                ),
                new HtmlDocument(
                        "https://www.example.com/hash-table",
                        "Hash Table",
                        "A hash table stores key value pairs and uses a hash function to compute the bucket where each key belongs. Lookups, insertions, and deletions run in constant time on average in practice. Collisions happen when two keys share a bucket, and they are resolved with chaining or open addressing techniques."
                ),
                new HtmlDocument(
                        "https://www.example.com/inverted-index",
                        "Inverted Index",
                        "An inverted index maps every word to the list of documents that contain it. Search engines build this structure once and reuse it for every query. Instead of scanning each page, the engine looks up the query terms and combines their lists, which makes keyword retrieval very fast and scalable."
                ),
                new HtmlDocument(
                        "https://www.example.com/java-arraylist",
                        "Java ArrayList",
                        "The Java ArrayList class is a resizable array that implements the List interface. It allows fast random access by index and grows automatically when it becomes full. Adding an element at the end is cheap and simple on average, while inserting or removing in the middle requires shifting many elements."
                ),
                new HtmlDocument(
                        "https://www.example.com/quick-sort",
                        "Quick Sort Algorithm",
                        "Quick sort is a divide and conquer algorithm that selects a pivot element and partitions the array into smaller and larger values. It then sorts each part recursively and independently. The average running time is O(n log n), although poor pivot choices can cause a worst case of O(n squared)."
                ),
                new HtmlDocument(
                        "https://www.example.com/dijkstra",
                        "Dijkstra Shortest Path",
                        "Dijkstra's algorithm finds the shortest path from a source vertex to every other vertex in a weighted graph with no negative edges. It repeatedly picks the unvisited vertex with the smallest distance and relaxes its edges. A priority queue makes the algorithm efficient for large graphs and real road networks."
                ),
                new HtmlDocument(
                        "https://www.example.com/tf-idf",
                        "TF-IDF Ranking",
                        "TF-IDF scores how important a word is to a document within a collection. Term frequency counts how often the word appears in the document, while inverse document frequency lowers the weight of words that appear in many documents. Search engines multiply the two values to rank pages for a query."
                ),
                new HtmlDocument(
                        "https://www.example.com/web-crawler",
                        "Web Crawler",
                        "A web crawler is a program that visits web pages, downloads their content, and extracts the links they contain. New links are added to a queue so the crawler can visit them later on. Crawlers collect the URLs, titles, and bodies that a search engine needs to build its index."
                ),
                new HtmlDocument(
                        "https://www.example.com/linked-list",
                        "Linked List",
                        "A linked list is a linear data structure in which each node stores a value and a reference to the next node. Insertion and deletion are fast when the position is known, because no elements need to move. However, reaching an element requires walking through the list from the beginning."
                ),
                new HtmlDocument(
                        "https://www.example.com/priority-queue",
                        "Priority Queue and Heap",
                        "A priority queue always removes the element with the highest priority first. It is usually implemented with a binary heap stored in an array. Insertion and removal both take O(log n) time per operation. Search engines use heaps to keep only the top ranked results while scanning many scored documents."
                )
        ));

        return documents;
    }

    public static ArrayList<HtmlDocument> getHardCodedDataset100Words() {

        ArrayList<HtmlDocument> documents = new ArrayList<>(List.of(
                new HtmlDocument(
                        "https://www.example.com/binary-search-tree",
                        "Binary Search Tree",
                        "A binary search tree is a data structure that stores keys in sorted order. Each node has a left child with a smaller key and a right child with a larger key. Searching, inserting, and deleting take O(log n) time on average, but a skewed tree degrades to O(n). Balanced variants such as AVL trees and red black trees use rotations to keep the height small. An in order traversal of a binary search tree visits the keys in ascending order, which makes the structure useful for ranges, sorted output, and ordered lookups in many different real world software applications."
                ),
                new HtmlDocument(
                        "https://www.example.com/hash-table",
                        "Hash Table",
                        "A hash table stores key value pairs and uses a hash function to compute the bucket where each key belongs. Lookups, insertions, and deletions run in constant time on average. Collisions happen when two keys share a bucket, and they are resolved with chaining or open addressing techniques. When the load factor grows too high, the table resizes and rehashes every key to keep operations fast. Hash tables do not keep their keys in any particular sorted order. Java provides HashMap and HashSet, which are built on this idea and are among the most commonly used classes in everyday programming."
                ),
                new HtmlDocument(
                        "https://www.example.com/inverted-index",
                        "Inverted Index",
                        "An inverted index maps every word to the list of documents that contain it. Search engines build this structure once and reuse it for every query. Instead of scanning each page, the engine looks up the query terms and combines their lists, which makes keyword retrieval very fast. Each entry can also store term frequencies and the positions of the word, so that ranking and phrase search become possible. Building the index requires tokenizing every document, removing stop words, and normalizing the text so that different forms of the same word match. This work is done only once per collection."
                ),
                new HtmlDocument(
                        "https://www.example.com/java-arraylist",
                        "Java ArrayList",
                        "The Java ArrayList class is a resizable array that implements the List interface. It allows fast random access by index and grows automatically when it becomes full. Adding an element at the end is cheap on average, while inserting or removing in the middle requires shifting many elements. Internally it keeps an array and creates a larger one when capacity runs out. Compared with a LinkedList, an ArrayList uses less memory per element and is usually faster for reading, which makes it the default choice for storing collections of objects in Java programs. This explains its wide popularity among students."
                ),
                new HtmlDocument(
                        "https://www.example.com/quick-sort",
                        "Quick Sort Algorithm",
                        "Quick sort is a divide and conquer algorithm that selects a pivot element and partitions the array into smaller and larger values. It then sorts each part recursively. The average running time is O(n log n), although poor pivot choices can cause a worst case of O(n squared). Choosing a random pivot or the median of three elements reduces that risk. Quick sort sorts in place and has good cache behavior, so it is often faster in practice than merge sort, even though it is not stable and may reorder equal elements. Libraries often use a hybrid of this idea."
                ),
                new HtmlDocument(
                        "https://www.example.com/dijkstra",
                        "Dijkstra Shortest Path",
                        "Dijkstra's algorithm finds the shortest path from a source vertex to every other vertex in a weighted graph with no negative edges. It repeatedly picks the unvisited vertex with the smallest distance and relaxes its edges. A priority queue makes the algorithm efficient for large graphs, giving a running time of O((V plus E) log V). The algorithm is used in route planning, network routing, and navigation systems. When edge weights can be negative, the Bellman Ford algorithm is used instead because Dijkstra's approach may produce incorrect distances in that case. It is a classic example of a greedy algorithm."
                ),
                new HtmlDocument(
                        "https://www.example.com/tf-idf",
                        "TF-IDF Ranking",
                        "TF-IDF scores how important a word is to a document within a collection. Term frequency counts how often the word appears in the document, while inverse document frequency lowers the weight of words that appear in many documents. Search engines multiply the two values to rank pages for a query. A word such as the receives a very low score because it appears everywhere, while a rare technical word receives a high score. Many systems also give extra weight to matches in the title and normalize scores by document length so that long pages do not dominate the final results."
                ),
                new HtmlDocument(
                        "https://www.example.com/web-crawler",
                        "Web Crawler",
                        "A web crawler is a program that visits web pages, downloads their content, and extracts the links they contain. New links are added to a queue so the crawler can visit them later. Crawlers collect the URLs, titles, and bodies that a search engine needs to build its index. A polite crawler respects the robots file of each site, limits its rate, and avoids visiting the same address twice by keeping a set of visited URLs. Breadth first crawling discovers pages close to the starting point first, while depth first crawling follows one chain of links as far as possible."
                ),
                new HtmlDocument(
                        "https://www.example.com/linked-list",
                        "Linked List",
                        "A linked list is a linear data structure in which each node stores a value and a reference to the next node. Insertion and deletion are fast when the position is known, because no elements need to move. However, reaching a specific element requires walking through the list from the beginning. A doubly linked list also stores a reference to the previous node, which allows traversal in both directions. Linked lists are the basis for stacks, queues, and also the chaining method used in hash tables, and Java provides the LinkedList class that implements both the List and Deque interfaces."
                ),
                new HtmlDocument(
                        "https://www.example.com/priority-queue",
                        "Priority Queue and Heap",
                        "A priority queue always removes the element with the highest priority first. It is usually implemented with a binary heap stored in an array. Insertion and removal both take O(log n) time. Search engines use heaps to keep only the top ranked results while scanning many scored documents. A min heap of size k stores the best k scores seen so far and discards the smallest whenever a better document arrives. This approach needs far less memory than sorting every result and runs in O(n log k) time, which is efficient when k is small. Java provides the PriorityQueue class."
                )
        ));

        return documents;
    }
    public static ArrayList<HtmlDocument> getHardCodedDataset150Words() {

        ArrayList<HtmlDocument> documents = new ArrayList<>(List.of(
                new HtmlDocument(
                        "https://www.example.com/binary-search-tree",
                        "Binary Search Tree",
                        "A binary search tree is a data structure that stores keys in sorted order. Each node has a left child with a smaller key and a right child with a larger key. Searching, inserting, and deleting take O(log n) time on average, but a skewed tree degrades to O(n). Balanced variants such as AVL trees and red black trees use rotations to keep the height small. An in order traversal of a binary search tree visits the keys in ascending order, which makes the structure useful for ranges, sorted output, and ordered lookups in many different real world software applications. Deleting a node with two children is the hardest case, because the node is replaced by its in order successor. Self balancing trees guarantee logarithmic height, while a plain tree built from sorted input becomes a linked list. Databases and libraries use balanced trees to store ordered maps and sets."
                ),
                new HtmlDocument(
                        "https://www.example.com/hash-table",
                        "Hash Table",
                        "A hash table stores key value pairs and uses a hash function to compute the bucket where each key belongs. Lookups, insertions, and deletions run in constant time on average. Collisions happen when two keys share a bucket, and they are resolved with chaining or open addressing techniques. When the load factor grows too high, the table resizes and rehashes every key to keep operations fast. Hash tables do not keep their keys in any particular sorted order. Java provides HashMap and HashSet, which are built on this idea and are among the most commonly used classes in everyday programming. A good hash function spreads keys evenly across buckets and is fast to compute. Poor hash functions cause many collisions, which slows lookups down toward linear time. Open addressing stores every entry inside the array itself, while chaining keeps a list in each bucket. Caches and indexes rely on hashing."
                ),
                new HtmlDocument(
                        "https://www.example.com/inverted-index",
                        "Inverted Index",
                        "An inverted index maps every word to the list of documents that contain it. Search engines build this structure once and reuse it for every query. Instead of scanning each page, the engine looks up the query terms and combines their lists, which makes keyword retrieval very fast. Each entry can also store term frequencies and the positions of the word, so that ranking and phrase search become possible. Building the index requires tokenizing every document, removing stop words, and normalizing the text so that different forms of the same word match. This work is done only once per collection. Query processing becomes a merge of sorted lists. For an and query the engine intersects the lists, and for an or query it combines them. Compression techniques keep the lists small, so large collections fit in memory. Ranking functions such as TF-IDF use stored frequencies to order the matching documents."
                ),
                new HtmlDocument(
                        "https://www.example.com/java-arraylist",
                        "Java ArrayList",
                        "The Java ArrayList class is a resizable array that implements the List interface. It allows fast random access by index and grows automatically when it becomes full. Adding an element at the end is cheap on average, while inserting or removing in the middle requires shifting many elements. Internally it keeps an array and creates a larger one when capacity runs out. Compared with a LinkedList, an ArrayList uses less memory per element and is usually faster for reading, which makes it the default choice for storing collections of objects in Java programs. This explains its wide popularity among students. Because elements sit next to each other in memory, iteration is quick. Developers can reserve capacity in advance to avoid resizing when the size is known. An ArrayList is not synchronized, so concurrent code should wrap it or use a safe alternative. Generics let it store any object type safely."
                ),
                new HtmlDocument(
                        "https://www.example.com/quick-sort",
                        "Quick Sort Algorithm",
                        "Quick sort is a divide and conquer algorithm that selects a pivot element and partitions the array into smaller and larger values. It then sorts each part recursively. The average running time is O(n log n), although poor pivot choices can cause a worst case of O(n squared). Choosing a random pivot or the median of three elements reduces that risk. Quick sort sorts in place and has good cache behavior, so it is often faster in practice than merge sort, even though it is not stable and may reorder equal elements. Libraries often use a hybrid of this idea. The partition step moves every element smaller than the pivot to its left and every larger element to its right. Recursion stops at zero or one element. Worst case behavior appears on already sorted input if the first element is always chosen as the pivot, which careful pivot selection avoids."
                ),
                new HtmlDocument(
                        "https://www.example.com/dijkstra",
                        "Dijkstra Shortest Path",
                        "Dijkstra's algorithm finds the shortest path from a source vertex to every other vertex in a weighted graph with no negative edges. It repeatedly picks the unvisited vertex with the smallest distance and relaxes its edges. A priority queue makes the algorithm efficient for large graphs, giving a running time of O((V plus E) log V). The algorithm is used in route planning, network routing, and navigation systems. When edge weights can be negative, the Bellman Ford algorithm is used instead because Dijkstra's approach may produce incorrect distances in that case. It is a classic example of a greedy algorithm. Each vertex keeps a tentative distance that starts at infinity, except the source, which starts at zero. When a shorter route to a neighbor is found, its distance is updated and the neighbor is queued again. The algorithm stops once all vertices are finalized, and parent links reconstruct the path."
                ),
                new HtmlDocument(
                        "https://www.example.com/tf-idf",
                        "TF-IDF Ranking",
                        "TF-IDF scores how important a word is to a document within a collection. Term frequency counts how often the word appears in the document, while inverse document frequency lowers the weight of words that appear in many documents. Search engines multiply the two values to rank pages for a query. A word such as the receives a very low score because it appears everywhere, while a rare technical word receives a high score. Many systems also give extra weight to matches in the title and normalize scores by document length so that long pages do not dominate the final results. The logarithm in the inverse document frequency formula prevents very rare words from receiving extreme values. Each document becomes a vector of weighted terms, and cosine similarity compares that vector with the query vector. Smoothing avoids division by zero. TF-IDF is simple, fast, and a strong baseline against newer methods."
                ),
                new HtmlDocument(
                        "https://www.example.com/web-crawler",
                        "Web Crawler",
                        "A web crawler is a program that visits web pages, downloads their content, and extracts the links they contain. New links are added to a queue so the crawler can visit them later. Crawlers collect the URLs, titles, and bodies that a search engine needs to build its index. A polite crawler respects the robots file of each site, limits its rate, and avoids visiting the same address twice by keeping a set of visited URLs. Breadth first crawling discovers pages close to the starting point first, while depth first crawling follows one chain of links as far as possible. The frontier queue decides which address is fetched next, and priorities can favor important or changing pages. After downloading a page, the crawler parses the markup, normalizes each link, and discards duplicates. Failures such as timeouts and broken links are recorded so the crawler can retry later or skip them."
                ),
                new HtmlDocument(
                        "https://www.example.com/linked-list",
                        "Linked List",
                        "A linked list is a linear data structure in which each node stores a value and a reference to the next node. Insertion and deletion are fast when the position is known, because no elements need to move. However, reaching a specific element requires walking through the list from the beginning. A doubly linked list also stores a reference to the previous node, which allows traversal in both directions. Linked lists are the basis for stacks, queues, and also the chaining method used in hash tables, and Java provides the LinkedList class that implements both the List and Deque interfaces. A singly linked list can insert at its head in constant time, which makes it a natural fit for stacks. Memory is allocated one node at a time, so no large block is needed. The price is extra memory for references and poor cache behavior, because nodes may be scattered."
                ),
                new HtmlDocument(
                        "https://www.example.com/priority-queue",
                        "Priority Queue and Heap",
                        "A priority queue always removes the element with the highest priority first. It is usually implemented with a binary heap stored in an array. Insertion and removal both take O(log n) time. Search engines use heaps to keep only the top ranked results while scanning many scored documents. A min heap of size k stores the best k scores seen so far and discards the smallest whenever a better document arrives. This approach needs far less memory than sorting every result and runs in O(n log k) time, which is efficient when k is small. Java provides the PriorityQueue class. A heap is a complete binary tree, so it fits neatly into an array where the children of index i are at positions 2i+1 and 2i+2. Insertion adds the item at the end and sifts it up, while removal swaps the root with the last item and sifts it down."
                )
        ));

        return documents;
    }
}
