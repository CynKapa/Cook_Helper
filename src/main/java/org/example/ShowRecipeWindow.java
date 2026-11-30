package org.example;

import javax.swing.*;
import java.io.*;

public class ShowRecipeWindow {
    private final static Ingredient ingredient = new Ingredient();
    private final static Utensil utensil = new Utensil();
    private final static Time time = new Time();

    public ShowRecipeWindow(File file) {
        JFrame frame = new JFrame("Show Recipe Window");
        UIManager uiManager = new UIManager();

        uiManager.setUpFrame(frame);

        //Create a recipe name label
        JLabel name = new JLabel(file.getName().substring(0, file.getName().lastIndexOf(".")).replace('_', ' '));
        uiManager.styleTitleLabel(name);
        frame.add(name);
        frame.add(Box.createVerticalStrut(20));

        //Create a panel to store the combobox and other components
        JPanel panel = new JPanel();
        uiManager.styleRecipeAdjustmentPanel(panel);
        JPanel comboBoxPanel = new JPanel();
        uiManager.styleRecipeAdjustmentComboBoxPanel(comboBoxPanel);

        //Create a label for the combo box panel
        JLabel text = new JLabel("Here you can select the number of servings for the recipe.");
        uiManager.styleRecipeAdjustmentTextLabel(text);
        panel.add(text);

        //Create a combobox to edit the amount of servings and adjust the recipe accordingly
        Integer[] servings = {1, 2, 3, 4, 5, 6};
        JComboBox<Integer> amountComboBox = new JComboBox<>(servings);
        JButton adjustButton = new JButton("Adjust recipe");
        uiManager.styleRecipeAdjustmentComboBox(amountComboBox);
        uiManager.styleRecipeAdjustmentButton(adjustButton);

        comboBoxPanel.add(amountComboBox);
        comboBoxPanel.add(adjustButton);
        panel.add(comboBoxPanel);
        frame.add(panel);

        frame.add(Box.createVerticalStrut(20));

        //A scroll panel to store the text area
        JScrollPane scrollPane = new JScrollPane();

        // Text Area
        JTextArea showRecipeTextArea = new JTextArea();
        //Add content in text area
        uiManager.styleTextArea(showRecipeTextArea);
        printRecipe(file, 1, showRecipeTextArea);

        //add scroll pane to frame
        scrollPane.setViewportView(showRecipeTextArea);
        uiManager.styleScrollPane(scrollPane);
        frame.add(scrollPane);

        frame.setVisible(true);

        //Add action listener for the OK Button
        adjustButton.addActionListener(e -> {
            int serving = (amountComboBox.getSelectedItem() != null) ? (int) amountComboBox.getSelectedItem() : 1;
            showRecipeTextArea.setText("");
            printRecipe(file, serving, showRecipeTextArea);
            SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
        });
    }

    //Part 1 method
    public void printRecipe(File file, int multiplier, JTextArea textArea) {
        String filePath=file.getAbsolutePath();

        ingredient.getTotalAmount(ingredient.getIngredientsArray(), textArea, multiplier, file);
        utensil.findUtensils(utensil.getUtensils(), filePath);
        utensil.getUtensils(utensil.getUtensils(), textArea);
        time.getTime(time.getTimesArray(), filePath);
        time.calculateTime(time.getTimesArray(), textArea);
        ingredient.adjustAmounts(multiplier, filePath, textArea);
    }

}