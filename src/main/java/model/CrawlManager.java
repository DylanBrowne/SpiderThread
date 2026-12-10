
package model;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.function.Consumer;

public class CrawlManager {

    private final Queue<String> myUrlQueue = new ArrayDeque<>();

    private final Set<String> myDiscoveredUrls = new HashSet<>();

    private final Set<String> myVisitedUrls = new HashSet<>();

    private final WebCrawler myWebCrawler = new WebCrawler();

    public CrawlManager(final String theUrl) {
        myUrlQueue.add(theUrl);
        myDiscoveredUrls.add(theUrl);
    }

    public void startCrawl(final Consumer<CrawlProgress> theProgressListener) {

        while (!myUrlQueue.isEmpty()) {

            String currentUrl = myUrlQueue.poll();

            if (!myVisitedUrls.add(currentUrl)) {
                continue;
            }

            publishProgress(currentUrl, theProgressListener);

            try {
                System.out.println("Crawling: " + currentUrl);

                URI baseUri = URI.create(currentUrl);

                // Process one webpage
                for (String url : myWebCrawler.crawl(currentUrl)) {

                    String normalizedUrl = UrlNormalizer.normalizeUrl(baseUri.toString(), url);

                    if (normalizedUrl != null && myDiscoveredUrls.add(normalizedUrl)) {
                        myUrlQueue.add(normalizedUrl);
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

            publishProgress(null, theProgressListener);
        }

        System.out.println("Crawling completed.");
    }

    private void publishProgress(final String theCurrentUrl, final Consumer<CrawlProgress> theProgressListener) {

        CrawlProgress progress = new CrawlProgress(
            theCurrentUrl,
            Set.copyOf(myVisitedUrls),
            List.copyOf(myUrlQueue)
        );

        theProgressListener.accept(progress);
    }
}
