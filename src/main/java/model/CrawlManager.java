
package model;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class CrawlManager {

    private final Queue<String> myUrlQueue = new ArrayDeque<>();

    private final Set<String> myDiscoveredUrls = new HashSet<>();

    private final Set<String> myVisitedUrls = new HashSet<>();

    private final WebCrawler myWebCrawler = new WebCrawler();

    public CrawlManager(final String theUrl) {
        myUrlQueue.add(theUrl);
        myDiscoveredUrls.add(theUrl);
    }

    public void startCrawl() {

        while (!myUrlQueue.isEmpty()) {

            String currentUrl = myUrlQueue.poll();

            if (!myVisitedUrls.add(currentUrl)) {
                continue;
            }

            try {
                System.out.println("Crawling: " + currentUrl);

                URI baseUri = URI.create(currentUrl);

                // Process one webpage
                for (String url : myWebCrawler.crawl(currentUrl)) {

                    // Resolve relative URLs
                    //URI absoluteUri = baseUri.resolve(url);

                    try {
                        URI absoluteUri = baseUri.resolve(url);

                        String discoveredUrl = absoluteUri.toString();

                        if (myDiscoveredUrls.add(discoveredUrl)) {
                            myUrlQueue.add(discoveredUrl);
                        }

                    } catch (IllegalArgumentException ex) {
                        System.err.println("Skipping malformed URL: " + url);
                    }
                }

            } catch (IOException ex) {
                System.err.println(
                    "Failed to fetch: " + currentUrl
                );
                ex.printStackTrace();

            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Crawling completed.");
    }
}
