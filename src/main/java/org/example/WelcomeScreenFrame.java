package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class WelcomeScreenFrame extends JFrame {
    private final static JFrame mainFrame = new JFrame("Cook Helper > Welcome");

    public WelcomeScreenFrame() {
        UIManager uiManager = new UIManager();

        uiManager.setUpFrame(mainFrame);

        JLabel textLabel = new JLabel("<html>"
                + "<div style='text-align: center; font-family: Segoe UI, Arial, sans-serif;'>"
                + "<h1 style='color: #663300FF; font-family: Georgia;'>Welcome to Cook Helper!</h1>"
                + "<p style='color: #6A9C89;'>Your personal assistant for organizing and executing recipes.</p>"
                + "<p style='color: #333;'>Here's how you can use Cook Helper:</p>"
                + "<ol style='text-align: left; display: inline-block;'>"
                + "<li><b style='color: #CD5C08;'>Load recipes:</b> <span style='color: #6A9C89;'>Upload your .cook files into the app.</span></li>"
                + "<li><b style='color: #CD5C08;'>Select recipes:</b> <span style='color: #6A9C89;'>Choose which recipes to work with.</span></li>"
                + "<li><b style='color: #CD5C08;'>Recipe Options:</b> <span style='color: #6A9C89;'>For each recipe, you can:</span>"
                + "  <ul>"
                + "    <li style='color: #333;'>View details, including steps and time.</li>"
                + "    <li style='color: #333;'>List only the ingredients.</li>"
                + "    <li style='color: #333;'>Execute the recipe using a timer.</li>"
                + "  </ul>"
                + "</li>"
                + "</ol>"
                + "<p style='color: #CD5C08; font-weight: bold;'>Get started by uploading your recipes!</p>"
                + "</div>"
                + "</html>");
        uiManager.styleWelcomeMessage(textLabel);
        mainFrame.add(textLabel);

        JPanel buttonPanel = new JPanel();
        uiManager.styleButtonPanel(buttonPanel);

        JButton continueButton = new JButton("Load Recipes");
        JButton exitButton = new JButton("Exit");
        uiManager.styleWelcomeButtons(continueButton, exitButton);

        // Add button to the panel with spacing
        buttonPanel.add(continueButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0))); // Horizontal spacing between buttons
        buttonPanel.add(exitButton);

        mainFrame.add(buttonPanel);

        continueButton.addActionListener(e -> {
            if(e.getSource() == continueButton) {
                //Create a new method that holds the file chooser
                setUpFileChooser();
                mainFrame.dispose();
                new LoadedFilesFrame();

            }
        });
        exitButton.addActionListener(e -> {
            if(e.getSource() == exitButton) {
                System.exit(0);
            }
        });
        mainFrame.setVisible(true);
    }

    private static void setUpFileChooser() {
        JFileChooser fileChooser = new JFileChooser();

        String recipesDirectory = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "recipes";

        fileChooser.setCurrentDirectory(new File(recipesDirectory));
        fileChooser.setMultiSelectionEnabled(true); // Enable multi-selection
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().endsWith(".cook");
            }

            @Override
            public String getDescription() {
                return "Cook Files (*.cook)";
            }
        });
        loadFiles(fileChooser);
    }

    private static void loadFiles(JFileChooser fileChooser) {
        int result = fileChooser.showOpenDialog(mainFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            File[] selectedFiles = fileChooser.getSelectedFiles(); // Retrieve all selected files

            if (selectedFiles.length > 0) {
                ArrayListCookFiles(selectedFiles);
            } else {
                JOptionPane.showMessageDialog(mainFrame, "No files selected");
            }
        } else {
            JOptionPane.showMessageDialog(mainFrame, "File selection was cancelled");
        }
    }

    //Adds all .cook files into an arraylist of files
    public static void ArrayListCookFiles(File[] selectedFiles) {
        if(selectedFiles != null) {
            for (File file : selectedFiles) {
                if (file.isFile() && file.getName().toLowerCase().endsWith(".cook")) {
                    Main.CookFilesAddFile(file);
                    System.out.println("File added: " + file.getAbsolutePath());
                } else {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid file skipped: " + file.getAbsolutePath());
                }
            }
        } else {
            JOptionPane.showMessageDialog(mainFrame, "The directory is empty or cannot be read");
        }
    }
}
