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
}
