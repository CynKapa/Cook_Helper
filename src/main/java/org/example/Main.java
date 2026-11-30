package org.example;

import java.io.*;
import java.util.ArrayList;

public class Main {
    private final static ArrayList<File> loadedCookFiles = new ArrayList<>(); //List to store files that have been loaded
    private final static ArrayList<File> cookFiles = new ArrayList<>(); //List to store .cook files

    //Getter to retrieve the array list of loaded files
    public static ArrayList<File> getLoadedCookFiles() {
        return loadedCookFiles;
    }

    //Method to add a new file to the cookFiles array list
    public static void CookFilesAddFile(File file) {
        cookFiles.add(file);
    }

    //Getter to retrieve the array list of files
    public static ArrayList<File> getCookFiles() {
        return cookFiles;
    }

    public static void main(String[] args) {
        new WelcomeScreenFrame(); //Initialize and display the welcome screen of the application
    }
}
