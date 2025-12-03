package com.pluralsight;


public class MainApp {
    public static void main(String[] args) {

        DataManager.loadConnection();
        DataManager.getMoviesByActor();

    }
}
