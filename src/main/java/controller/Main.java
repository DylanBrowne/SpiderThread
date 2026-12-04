package controller;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.Scanner;

import javafx.application.Application;
import model.HtmlParser;
import model.PageFetcher;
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

        HtmlParser htmlParser = new HtmlParser();

        Application.launch(SpiderThreadDashboard.class, theArgs);

        sc.close();

    }

    public void startCrawl(String theUrl) {
        try {
            HttpResponse fetcher = PageFetcher.fetchPage(theUrl);
            HtmlParser parser = new HtmlParser();
            parser.parse(fetcher.body().toString());
            
        } catch (IOException ex) {
            System.getLogger(Main.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (InterruptedException ex) {
            System.getLogger(Main.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}

