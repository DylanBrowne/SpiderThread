package controller;

import java.util.Scanner;
import java.util.function.Consumer;

import javafx.application.Application;
import model.CrawlManager;
import model.CrawlProgress;
import view.SpiderThreadDashboard;

public class Main {
    public Main() {

    }
    public static void main(String[] theArgs) {
        System.out.println("PROGRAM STARTED");
        // I want to develop a web crawler that has multithreading, PostgreSQL, indexing/searching, Spring Boot API, and Docker support.

        // I dont know where to begin.

        // Give my Java program a URL, download the webpage, and print its contents.

        // ----------------- URL RESPONSE RETRIEVER -----------------

        Scanner sc = new Scanner(System.in);


        //System.out.print("Please enter the URL: ");
        //final String theURL = sc.nextLine();

        Application.launch(SpiderThreadDashboard.class, theArgs);


        sc.close();

    }

    public void startCrawl(final String theUrl, final Consumer<CrawlProgress> theProgressListener) {
        CrawlManager manager = new CrawlManager(theUrl);
        manager.startCrawl(theProgressListener);
    }
}

