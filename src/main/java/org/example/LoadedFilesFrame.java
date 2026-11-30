package org.example;

import javax.swing.*;
import java.io.File;
import java.util.ArrayList;

public class LoadedFilesFrame extends JFrame {
    public LoadedFilesFrame() {
        JFrame frame = new JFrame("Cook Helper > Available Files");
        UIManager uiManager = new UIManager();

        uiManager.setUpFrame(frame);

        //Add a label for the checkbox
        JLabel frameTitle = new JLabel("Choose which recipes to work with");
        uiManager.styleTitleLabel(frameTitle);
        frame.add(frameTitle);

        //Create panel to store the checkbox
        JPanel panel = new JPanel();

        //Create checkbox
        ArrayList<JCheckBox> checkBoxList = new ArrayList<>();
        setUpCheckBox(checkBoxList, panel);

        //Add the checkbox panel to frame
        uiManager.styleCheckBoxPanel(panel, frame);

        //Create Submit button
        JButton submitButton = new JButton("Submit");
        uiManager.styleButton(submitButton, uiManager.getGreen());
        frame.add(submitButton);

        //Create a warning label
        JLabel emptyListMessage = new JLabel("No files uploaded");

        //Add action listener for the button
        submitButton.addActionListener(e -> {
            Main.getLoadedCookFiles().clear();

            for(JCheckBox checkBox : checkBoxList) {
                File loadedFile = Main.getCookFiles().get(checkBoxList.indexOf(checkBox));
                if(checkBox.isSelected() && checkBox.getText().equals(loadedFile.getName())) {
                    Main.getLoadedCookFiles().add(loadedFile);
                }
            }

            if(Main.getLoadedCookFiles().isEmpty()) {
                uiManager.styleEmptyListMessage(emptyListMessage);
                frame.add(emptyListMessage);
                frame.revalidate();
                frame.repaint();
                return;
            }

            frame.remove(emptyListMessage);
            frame.revalidate();
            frame.repaint();

            frame.setVisible(false);
            new WorkingRecipesFrame(frame);
        });

        frame.setVisible(true);
    }

    private void setUpCheckBox(ArrayList<JCheckBox> checkBoxList, JPanel panel) {
        //Add the file names as checkbox list
        for(File file : Main.getCookFiles()) {
            JCheckBox checkBox = getJCheckBox(file);

            //Add each checkBox to the panel
            checkBoxList.add(checkBox);
            panel.add(checkBox);
        }
    }

    private JCheckBox getJCheckBox(File file) {
        UIManager uiManager = new UIManager();
        JCheckBox checkBox = new JCheckBox(file.getName());
        uiManager.styleCheckBox(checkBox);
        return checkBox;
    }
}