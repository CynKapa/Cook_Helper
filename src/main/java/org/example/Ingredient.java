package org.example;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

class Ingredient {
    private String name;
    private double numeric_part;
    private String unit_of_measurement;
    private ArrayList<Ingredient> ingredientsArray = new ArrayList<>();

    public Ingredient(String name,double numeric_part, String unit_of_measurement) {
        this.numeric_part = numeric_part;
        this.unit_of_measurement = unit_of_measurement;
        this.name = name;
    }

    //empty constructor
    public Ingredient() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getNumeric_part() {
        return numeric_part;
    }

    public void setNumeric_part(double numeric_part) {
        this.numeric_part = numeric_part;
    }
    public String getUnit_of_measurement() {
        return unit_of_measurement;
    }
    public void setUnit_of_measurement(String unit_of_measurement) {
        this.unit_of_measurement = unit_of_measurement;
    }
    public ArrayList<Ingredient> getIngredientsArray() {
        return ingredientsArray;
    }

    @Override
    public String toString() {
        return name+"{"+ numeric_part+ unit_of_measurement + '}';
    }

    //A method that returns the list of ingredients adjusted for a certain amount of people.
    public void getTotalAmount(ArrayList<Ingredient> array, JTextArea textArea, double multiplier, File file) {
        HashMap<String, Double> ingredientOriginalTotals = new HashMap<>();
        HashMap<String, String> ingredientUnits = new HashMap<>();

        findIngredients(array, file);

        for (Ingredient ingredientItem : array) {
            // Update the original total amount for each ingredient
            ingredientOriginalTotals.put(
                    ingredientItem.getName(),
                    ingredientOriginalTotals.getOrDefault(ingredientItem.getName(), 0.0) + ingredientItem.getNumeric_part()
            );

            // Store the unit of measurement (ensure consistency)
            String existingUnit = ingredientUnits.get(ingredientItem.getName());
            if (existingUnit != null && !existingUnit.equals(ingredientItem.getUnit_of_measurement())) {
                System.err.println("Inconsistent unit for " + ingredientItem.getName());
            } else if (existingUnit == null) {
                ingredientUnits.put(ingredientItem.getName(), ingredientItem.getUnit_of_measurement());
            }
        }
        array.clear(); // Clear the array after processing each file

        // Clear the JTextArea before appending new results
        textArea.setText("");

        // Print the total amounts dynamically using the multiplier
        textArea.append("Υλικά\n");

        for (String name : ingredientOriginalTotals.keySet()) {
            double originalAmount = ingredientOriginalTotals.get(name);
            textArea.append("\t" + name + " " + (originalAmount * multiplier) + " " + ingredientUnits.get(name) + "\n");
        }
    }

    // Method that retrieves all the ingredients from one or multiple files and adds them to an ArrayList of ingredients
    public static void findIngredients(ArrayList<Ingredient> ingredientsArray, File file) {
        // Handle null or invalid file input
        if (file == null || !file.exists() || !file.isFile()) {
            System.err.println("Error: Invalid file provided.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            // Read the file line by line
            while ((line = reader.readLine()) != null) {
                int start = line.indexOf('@');
                int end = line.indexOf('}');

                while (start != -1 && end != -1 && start < end) {
                    Ingredient ingredient = new Ingredient("", 0, "");

                    // Extract the name of the ingredient
                    int nameStart = start + 1;
                    int nameEnd = line.indexOf('{', nameStart);
                    if (nameEnd != -1 && nameEnd < end) {
                        String ingredientName = line.substring(nameStart, nameEnd).trim();
                        ingredient.setName(ingredientName);

                        // Extract the numeric part and the unit of measurement
                        int percentIndex = line.indexOf('%', nameEnd);

                        // Case: @ingredient_name{numeric_part}
                        if (percentIndex == -1) {
                            String numberPart = line.substring(nameEnd + 1, end).trim();
                            double numericPart = Double.parseDouble(numberPart);
                            ingredient.setNumeric_part(numericPart);
                            ingredient.setUnit_of_measurement("");
                            ingredientsArray.add(ingredient);
                        }

                        // Case: @ingredient_name{numeric_part%unit_measurement_part}
                        else if (percentIndex != -1 && percentIndex < end) {
                            String numberPart = line.substring(nameEnd + 1, percentIndex).trim();
                            String wordPart = line.substring(percentIndex + 1, end).trim();

                            // Split the numeric part by '-'
                            String[] numberParts = numberPart.split("-");

                            // Use the second number if it's a range
                            double numericPart;
                            if (numberParts.length == 2) {
                                numericPart = Double.parseDouble(numberParts[1].trim());
                            } else {
                                numericPart = Double.parseDouble(numberPart.trim());
                            }

                            // Store the numeric part and the unit of measurement
                            ingredient.setNumeric_part(numericPart);
                            ingredient.setUnit_of_measurement(wordPart);
                            ingredientsArray.add(ingredient);
                        }
                    }

                    // Move to the next potential match
                    start = line.indexOf('@', end);
                    end = line.indexOf('}', start);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing the number: " + e.getMessage());
        }
    }

    public void adjustAmounts(double multiplier, String filePath, JTextArea textArea) {
        //similar to findIngredients method it finds the ingredients and multiplies them by the multiplier value
        ArrayList<String> adjustedRecipe = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int start = line.indexOf('@');
                int end = line.indexOf('}');

                while (start != -1 && end != -1 && start < end) {
                    int nameStart = start + 1;
                    int nameEnd = line.indexOf('{', nameStart);

                    if (nameEnd != -1 && nameEnd < end) {
                        int percentIndex = line.indexOf('%', nameEnd);

                        if (percentIndex == -1) {
                            String numberPart = line.substring(nameEnd + 1, end).trim();
                            try {
                                double numericPart = Double.parseDouble(numberPart);
                                numericPart *= multiplier;
                                line = line.substring(0, nameEnd + 1) + numericPart + line.substring(end);
                            } catch (NumberFormatException e) {
                                System.err.println("Invalid numeric value: " + numberPart);
                            }
                        } else if (percentIndex < end) {
                            String numberPart = line.substring(nameEnd + 1, percentIndex).trim();
                            String wordPart = line.substring(percentIndex + 1, end).trim();
                            try {
                                double numericPart = Double.parseDouble(numberPart);
                                numericPart *= multiplier;
                                line = line.substring(0, nameEnd + 1) + numericPart + "%" + wordPart + line.substring(end);
                            } catch (NumberFormatException e) {
                                System.err.println("Invalid numeric value: " + numberPart);
                            }
                        }
                    }

                    start = line.indexOf('@', end);
                    end = line.indexOf('}', start);
                }
                adjustedRecipe.add(line);
            }
            showSteps(adjustedRecipe, textArea);
        } catch (IOException e) {
            System.err.println("Error processing the file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //shows the ingredient steps
    public void showSteps(ArrayList<String> steps, JTextArea textArea) {
        textArea.append("Βήματα\n");
        int index = 1;

        // Iterate over each step in the ArrayList
        for (String step : steps) {
            if (step.trim().isEmpty()) {
                continue;
            }
            textArea.append("\t" + (index++) + ". " + step + "\n");
        }
    }
}