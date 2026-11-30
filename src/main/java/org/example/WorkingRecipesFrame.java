package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class WorkingRecipesFrame extends JFrame {
    UIManager uiManager = new UIManager();

    public WorkingRecipesFrame(JFrame previousFrame) {
        JFrame frame = new JFrame("Cook Helper > Uploaded Files");
        uiManager.setUpFrame(frame);

        //Add a title label
        JLabel frameTitle = new JLabel("Uploaded Recipes");
        uiManager.styleTitleLabel(frameTitle);
        frame.add(frameTitle);
        frame.add(Box.createVerticalStrut(35));

        JScrollPane scrollPane = new JScrollPane();
        uiManager.styleScrollPane(scrollPane);

        JPanel container = new JPanel();
        uiManager.styleWorkingRecipesPanel(container);

        for (File file : Main.getLoadedCookFiles()) {
            JPanel panel = new JPanel();
            uiManager.styleWorkingRecipesComboBoxPanel(panel);

            // Create and set up the recipe name label
            String recipeName = file.getName().substring(0, file.getName().lastIndexOf('.')).replace('_', ' ');
            JLabel recipeNameLabel = new JLabel(recipeName);
            uiManager.styleRecipeName(recipeNameLabel);
            panel.add(recipeNameLabel);
            panel.add(Box.createHorizontalGlue());

            // Create the dropdown menu
            String[] options = {"Select an option", "Show recipe", "List ingredients", "Execute recipe"};
            JComboBox<String> comboBox = new JComboBox<>(options);
            comboBox.setMaximumSize(new Dimension(125, 25));
            panel.add(comboBox);
            container.add(panel);
            container.add(Box.createVerticalStrut(10));

            // Add event listener for this combo box
            comboBox.addActionListener(e -> {
                String selectedOption = (String) comboBox.getSelectedItem();
                if ("Show recipe".equals(selectedOption)) {
                    // Handle "Show recipe" action
                    new ShowRecipeWindow(file);
                } else if ("List ingredients".equals(selectedOption)) {
                    // Handle "Ingredient list" action
                    new IngredientsListWindow(file);
                } else if ("Execute recipe".equals(selectedOption)) {
                    // Handle "Execute recipe" action
                    new TimerWindow(file);
                }
            });
        }
        scrollPane.setViewportView(container);
        frame.add(scrollPane);

        //Create empty space between the panel and the button
        frame.add(Box.createVerticalStrut(10));

        //Create a button to display the ingredients from all the recipes listed
        JButton listAllIngredientsButton = new JButton("List All Ingredients");
        uiManager.styleButton(listAllIngredientsButton, uiManager.getMutedTeal());
        //Create a button to returning to the loaded files list
        JButton returnButton = new JButton("Edit Current Recipes");
        uiManager.styleButton(returnButton, uiManager.getLightGray());

        //Create a button panel
        JPanel buttonPanel = new JPanel();
        uiManager.styleButtonPanel(buttonPanel);
        buttonPanel.add(listAllIngredientsButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(returnButton);
        frame.add(buttonPanel);

        listAllIngredientsButton.addActionListener(e -> {
            if(e.getSource() == listAllIngredientsButton) {
                listIngredients();
            }
        });
        returnButton.addActionListener(e -> {
            if(e.getSource() == returnButton) {
                frame.dispose();
                previousFrame.setVisible(true);
            }
        });

        // Show the frame
        frame.setVisible(true);
    }

    private void listIngredients() {
        JFrame frame = new JFrame("List Ingredients");
        uiManager.setUpShoppingList(frame);
        JLabel label = new JLabel("Shopping List");
        uiManager.styleTitleLabel(label);
        frame.add(label);
        JTextArea textArea = new JTextArea();
        uiManager.styleShoppingListTextArea(textArea);
        ArrayList<File> loadedCookFiles = Main.getLoadedCookFiles();
        calculateAndDisplayTotalIngredients(loadedCookFiles, textArea);
        JScrollPane scrollPane = new JScrollPane(textArea);
        uiManager.styleShoppingListScrollPane(scrollPane);
        frame.add(scrollPane);
        frame.setVisible(true);
    }

    public void calculateAndDisplayTotalIngredients(ArrayList<File> loadedCookFiles, JTextArea textArea) {
        HashMap<String, Double> ingredientTotals = new HashMap<>();
        HashMap<String, String> ingredientUnits = new HashMap<>();
        ArrayList<Ingredient> ingredientsArray = new ArrayList<>();

        for (File file : loadedCookFiles) {
            // Extract ingredients from each file
            Ingredient.findIngredients(ingredientsArray, file);
            // Check for unit consistency
            for (Ingredient ingredient : ingredientsArray) {
                String name = ingredient.getName();
                String unit = ingredient.getUnit_of_measurement();
                double amount = ingredient.getNumeric_part();

                // Convert units to a base unit e.g. "gr" for solids and "ml" for liquids
                if ("kg".equals(unit)) {
                    amount *= 1000; // Convert to grams
                    unit = "gr";
                } else if ("L".equals(unit)) {
                    amount *= 1000; // Convert to milliliters
                    unit = "ml";
                } else if ("tablespoon".equals(unit) || "tablespoons".equals(unit)) {
                    amount *= 10; // Convert to grams
                    unit = "gr";
                } else if ("teaspoon".equals(unit) || "teaspoons".equals(unit)) {
                    amount *= 5; // Convert to grams
                    unit = "gr";
                } else if ("pinch".equals(unit) || "pinches".equals(unit)) {
                    amount /= 2.811950;
                    unit = "gr";
                }

                // Add to totals
                ingredientTotals.put(name, ingredientTotals.getOrDefault(name, 0.0) + amount);

                // Check unit consistency
                if (ingredientUnits.containsKey(name) && !ingredientUnits.get(name).equals(unit)) {
                    System.err.println("Inconsistent unit for " + name);
                } else {
                    ingredientUnits.put(name, unit);
                }
            }
            ingredientsArray.clear(); // Clear the list after processing each file
        }

        // Display the results in the JTextArea
        textArea.setText(""); // Clear previous text

        for (String name : ingredientTotals.keySet()) {
            double totalAmount = ingredientTotals.get(name);
            String unit = ingredientUnits.get(name);
            textArea.append("\t" + name + ": " + totalAmount + " " + unit + "\n");
        }
    }

}