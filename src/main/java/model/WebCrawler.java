package model;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

// This class takes HTML content fetched by PageFetcher.java, parses it, and extracts links to be crawled further.
public class WebCrawler {
    public List<String> crawl(final String theUrl) throws IOException, InterruptedException {

        HttpResponse<String> response = PageFetcher.fetchPage(theUrl);

        HtmlParser parser = new HtmlParser();

        return parser.parse(response.body());
    }
}