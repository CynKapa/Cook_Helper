package org.example;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Time {
    private int minute;
    private ArrayList<Time> timesArray = new ArrayList<>();

    public Time() {
    }

    public int getMinute() {
        return minute;
    }
    public void setMinute(int minute) {
        this.minute = minute;
    }
    public ArrayList<Time> getTimesArray() {
        return timesArray;
    }

    //finds all time accuracies in a file and adds them into a time arraylist
    public  void getTime(ArrayList<Time> timeArray, String filePath)
    {
        timeArray.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int start = line.indexOf("~{");

                // Process all occurrences of time patterns in the line
                while (start != -1) {
                    int end = line.indexOf("}", start);

                    if (end != -1) {

                        String timeContent = line.substring(start + 2, end).trim();

                        if (timeContent.contains("%")) {
                            String numericPart = timeContent.split("%")[0].trim();

                            try {

                                int timeValue = Integer.parseInt(numericPart);
                                Time time = new Time();
                                time.setMinute(timeValue);

                                //adds time to arraylist
                                boolean timeExists = false;
                                for (Time t : timeArray) {
                                    if (t.getMinute() == time.getMinute()) {
                                        timeExists = true;
                                        break;
                                    }
                                }

                                if (!timeExists) {
                                    timeArray.add(time);
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Invalid time format: " + numericPart);
                            }
                        }
                    }

                    // Move to the next occurrence of "~{"
                    start = line.indexOf("~{", end);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //method that calculates the total time values
    //if the total time exceeds 1 hour it is converted into hours and minutes
    public void calculateTime(ArrayList<Time> timeArray, JTextArea textArea) {
        textArea.append("Συνολική ώρα\n");
        int totalTime = 0;
        for (Time time : timeArray) {
            totalTime += time.getMinute();
        }

        if(totalTime == 0) {
            textArea.append("\t" + "Δεν αναφέρεται" + "\n");
            return;
        }

        if(totalTime >= 60) {
            textArea.append("\t" + "~" + totalTime/60 + " hours and " + totalTime%60 + " minutes" + "\n");
        } else {
            textArea.append("\t" + "~" + totalTime + " minutes" + "\n");
        }

    }
}