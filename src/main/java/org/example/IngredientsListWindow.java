package org.example;

import javax.swing.*;
import java.io.File;

public class IngredientsListWindow {
    private final static Ingredient ingredient = new Ingredient();

    public IngredientsListWindow(File file) {
        JFrame frame = new JFrame("Ingredients List Window");
        UIManager uiManager = new UIManager();

        uiManager.setUpFrame(frame);

        //Create the file name label and add the label to frame
        JLabel recipeLabel = new JLabel(file.getName().substring(0, file.getName().lastIndexOf(".")).replace('_', ' '));
        uiManager.styleTitleLabel(recipeLabel);
        frame.add(recipeLabel);

        frame.add(Box.createVerticalStrut(20));

        //Create text area to store the output
        JTextArea recipeTextArea = new JTextArea();
        uiManager.styleTextArea(recipeTextArea);
        JScrollPane scrollPane = new JScrollPane(recipeTextArea);
        uiManager.styleScrollPane(scrollPane);
        frame.add(scrollPane);

        ingredient.adjustAmounts(1, file.getAbsolutePath(), recipeTextArea);
        ingredient.getTotalAmount(ingredient.getIngredientsArray(), recipeTextArea, 1, file);
        frame.setVisible(true);

    }
}