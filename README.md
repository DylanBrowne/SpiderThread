# SpiderThread

SpiderThread is a Java-based web crawler built from the ground up to explore the underlying concepts involved in web crawling, networking, and distributed information retrieval.

The project focuses on understanding how webpages are retrieved, how HTML is parsed, how URLs are discovered and tracked, and how crawling operations are coordinated. It is being developed incrementally, with the long-term goal of expanding into a multithreaded crawling and indexing system.

## Current Status

**In development**

Currently implemented:

- HTTP and HTTPS webpage retrieval using Java's `HttpClient`
- Custom HTML parsing without external parsing libraries
- HTML tag and text identification
- URL extraction from HTML
- Recursive crawling through discovered URLs
- URL queue management
- Visited and discovered URL tracking
- JavaFX graphical user interface
- Crawling progress reporting between the crawler and dashboard

Currently being developed:

- Non-blocking background crawling
- Crawl cancellation and stopping
- URL normalization and validation
- Improved error handling and HTTP response processing

Planned features:

- Multithreaded crawling
- Domain restrictions and crawl limits
- PostgreSQL persistence
- Content indexing and search
- Spring Boot REST API
- Docker support

## Technologies

- **Java 25**
- **Maven**
- **JavaFX**
- Java `HttpClient`
- HTTP / HTTPS
- TCP/IP networking
- Java Collections (`HashSet`, `Queue`, `List`)
- Java Concurrency

## Running the Application

### Prerequisites

- Java 25 or later
- Maven 3.9 or later

### Clone the Repository

```bash
git clone https://github.com/DylanBrowne/SpiderThread.git
cd SpiderThread
```

### Build the Project

```bash
mvn clean compile
```

### Run the Application

```bash
mvn javafx:run
```

## Architecture

SpiderThread follows a separation-of-concerns approach, with individual components responsible for different parts of the crawling process.

```text
                  Main
                   |
                   ▼
          SpiderThreadDashboard
                   |
                   ▼
              CrawlManager
                   |
                   ▼
               WebCrawler
                   |
          ┌────────┴────────┐
          ▼                 ▼
      PageFetcher       HtmlParser
          |                 |
          ▼                 ▼
      HttpClient       Discovered URLs
          |                 |
          ▼                 |
      HTML Content          |
          |                 |
          └────────┬────────┘
                   |
                   ▼
              CrawlManager
                   |
                   ▼
             URL Queue
```

### Main

Acts as the application's entry point and coordinates the initialization of the application.

### SpiderThreadDashboard

Provides a JavaFX graphical interface for interacting with the crawler.

The dashboard is responsible for:

- Accepting a starting URL
- Starting and stopping crawling operations
- Displaying crawling progress
- Displaying processed URLs
- Displaying URLs waiting in the queue
- Showing processed and queued URL counts

### CrawlManager

Coordinates the overall crawling process.

Its responsibilities include:

- Managing the URL queue
- Tracking discovered URLs
- Tracking visited URLs
- Coordinating webpage processing
- Adding newly discovered URLs to the queue
- Reporting crawling progress to the dashboard

### WebCrawler

Responsible for processing individual webpages.

It coordinates webpage retrieval and HTML parsing, allowing discovered URLs to be returned to the crawling process.

### PageFetcher

Responsible for retrieving webpage content using Java's `HttpClient`.

It handles HTTP requests and returns the server's response for further processing.

### HtmlParser

Responsible for traversing raw HTML and identifying tags, text, and URLs.

The parser is implemented manually rather than relying on external HTML parsing libraries. This provides an opportunity to explore how HTML content can be processed at a lower level.

### CrawlProgress

Provides a snapshot of crawling information to the dashboard.

It allows the user interface to display information about the current crawling operation without directly managing the crawler's internal collections.

## Crawling Workflow

SpiderThread uses a queue-based approach to discover and process webpages.

1. The user provides a starting URL.
2. The URL is added to the crawling queue.
3. `CrawlManager` retrieves the next URL.
4. `WebCrawler` processes the webpage.
5. `PageFetcher` retrieves its HTML content.
6. `HtmlParser` identifies and extracts URLs.
7. Newly discovered URLs are added to the queue.
8. The process continues until the queue is empty or crawling is stopped.

Sets are used to track discovered and visited URLs, helping prevent duplicate processing and unnecessary queue entries.

## Project Goals

The long-term goal is to develop SpiderThread into a complete web crawling and indexing application capable of:

1. Retrieving webpages over HTTP and HTTPS.
2. Parsing HTML and extracting relevant content.
3. Discovering and recursively crawling additional webpages.
4. Managing and processing multiple crawling operations.
5. Processing webpages concurrently.
6. Persisting crawled data in PostgreSQL.
7. Indexing webpage content for searching.
8. Exposing crawling and search functionality through a REST API.
9. Packaging and deploying the application using Docker.

## Project Structure

```text
SpiderThread/
├── pom.xml
└── src/
    └── main/
        └── java/
            ├── controller/
            │   └── Main.java
            ├── model/
            │   ├── CrawlManager.java
            │   ├── CrawlProgress.java
            │   ├── HtmlParser.java
            │   ├── PageFetcher.java
            │   ├── UrlNormalizer.java
            │   └── WebCrawler.java
            └── view/
                └── SpiderThreadDashboard.java
```

## Learning Objectives

SpiderThread is a learning project intended to develop practical experience with:

- HTTP protocols and networking
- TCP/IP communication
- Java application development
- HTML parsing
- Data structures and algorithms
- Object-oriented design and software architecture
- Java concurrency and multithreading
- Database design and persistence
- RESTful API development
- Search and indexing systems
- Containerization and deployment

The primary objective is to understand the systems and engineering decisions behind a web crawler while building something incrementally from the ground up.
