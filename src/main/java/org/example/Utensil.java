package org.example;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Utensil {

    private String name;
    private ArrayList<Utensil> utensilsArray = new ArrayList<>();

    public Utensil(String name) {
        this.name = name;
    }

    public Utensil() {
    } //empty constructor

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public ArrayList<Utensil> getUtensils() {
        return utensilsArray;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Utensil utensil = (Utensil) obj;
        return name != null && name.equals(utensil.name);
    }
    public String toString() {
        return name;  // Return the name of the utensil
    }

    @Override
    // Generates a hash code for the object based on the 'name' field.
    // If 'name' is null, it returns 0; otherwise, it uses the hashCode of 'name'.
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }

    //finds all utensils in one or multiple files and adds them into an arraylist of utensils
    public void findUtensils(ArrayList<Utensil> utensilsArray, String... filePath) {

        for (String i : filePath) {
            try (BufferedReader reader = new BufferedReader(new FileReader(i))) {

                String line;
                while ((line = reader.readLine()) != null)
                {

                    int start = line.indexOf('#');

                    while (start != -1)
                    {
                        int end = -1;
                        int whiteSpaceEnd = line.indexOf(' ', start);
                        int bracketEnd = line.indexOf('{', start);
                        int atCauseOfEnding = line.indexOf('@', start);    // The occurrence of '@'
                        int  tidleCauseOdEnding = line.indexOf('~', start);

                        //Determine the correct end of a utensil
                        // Check if there is a space  and handle based on occurrences of @ and ~
                        if (whiteSpaceEnd != -1)
                        {
                            // Check if @  appear before '{'
                            //case: #utensil....@ingredient_name{}
                            if ((atCauseOfEnding != -1 && atCauseOfEnding < bracketEnd) )
                            {
                                end = whiteSpaceEnd;  // Set end to the space
                            }

                            //Check if ~ appear before '{'
                            //case: #utensil....~{time_value}
                            else if(tidleCauseOdEnding != -1 && (tidleCauseOdEnding < bracketEnd))
                            {
                                end = whiteSpaceEnd;//Set end to the space
                            }
                            //if @ or ~ doesnt appear before {
                            else {

                                end = bracketEnd;  //  Set end '{'
                            }
                        }

                        //if there are no @ or ~ but there is {} e.g.
                        //case:  #fork big {}
                        if((whiteSpaceEnd!=-1) && (bracketEnd!=-1) && (atCauseOfEnding==-1) && (tidleCauseOdEnding==-1))
                        {
                            end=bracketEnd; //  Set end '{'
                        }
                        //if there are no @ or ~ and no {
                        //case:#fork
                        if((whiteSpaceEnd!=-1) && (bracketEnd==-1) && (atCauseOfEnding==-1) && (tidleCauseOdEnding==-1))
                        {
                            end=whiteSpaceEnd;
                        }


                        // extract the utensil name and add it to the arraylist
                        if (end != -1) {
                            Utensil utensil = new Utensil("");
                            String name = line.substring(start + 1, end).trim();
                            utensil.setName(name);

                            boolean utensilExists = false;
                            for (Utensil ut : utensilsArray) {

                                if (ut.getName().equals(utensil.getName()))
                                {
                                    utensilExists = true;
                                    break;
                                }
                            }
                            if (!utensilExists)
                            {
                                utensilsArray.add(utensil);
                            }

                            // Move to the next # (if any)
                            start = line.indexOf('#', end+1);

                        } else {
                            break;
                        }
                    }
                }

            } catch (IOException e) {
                System.err.println("Error reading the file: " + e.getMessage());
            }
        }
    }

    //method that prints the list of utensils
    public  void getUtensils(ArrayList<Utensil> array, JTextArea textArea) {
        Map<String, Integer> nameCount = new HashMap<>();
        // Avoid duplicates
        for (Utensil utensil : array) {
            nameCount.put(utensil.getName(), nameCount.getOrDefault(utensil.getName(), 0) + 1);
        }
        // Print the utensil names that occur exactly once
        textArea.append("Σκεύη\n");
        for (Utensil utensil : array) {
            if (nameCount.get(utensil.getName()) == 1) {
                textArea.append("\t" + utensil.getName() + "\n");
            }
        }
    }
}