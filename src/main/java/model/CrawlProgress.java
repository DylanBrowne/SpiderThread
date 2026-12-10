
package model;

import java.util.List;
import java.util.Set;

public record CrawlProgress(
        String currentUrl,
        Set<String> visitedUrls,
        List<String> queuedUrls) {

    public int getProcessedCount() {
        return visitedUrls.size();
    }

    public int getQueuedCount() {
        return queuedUrls.size();
    }
}
