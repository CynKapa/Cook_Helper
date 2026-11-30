package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UIManager {
    //Constructor
    public UIManager() {}

    //Set application's colors
    private final Color Background_Color = new Color(250, 240, 230);
    private final Color Light_Beige = new Color(255, 235, 200);
    private final Color Orange = new Color(235, 133, 40);
    private final Color Green = new Color(181, 193, 142);
    private final Color Brown = new Color(102, 51, 0);
    private final Color Dark_Brown = new Color(55, 46, 41);
    private final Color Light_Gray = new Color(200, 200, 200);
    private final Color Muted_Teal = new Color(77, 161, 169);
    private final Color Blue = new Color(0, 102, 204);
    private final Color Deep_Orange = new Color(204, 102, 0);
    private final Color Red = new Color(153, 0, 0);
    private final Color Cyan = new Color(0, 153, 153);

    public Color getGreen() { return Green; }
    public Color getLightGray() { return Light_Gray; }
    public Color getMutedTeal() { return Muted_Teal; }
    public Color getBlue() { return Blue; }
    public Color getDeepOrange() { return Deep_Orange; }
    public Color getRed() { return Red; }
    public Color getCyan() { return Cyan; }

    //Initialize frame's size, position and background color
    public void setUpFrame(JFrame frame) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(960, 600);
        frame.getContentPane().setBackground(Background_Color);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(Box.createVerticalStrut(40), BorderLayout.NORTH);
        frame.setLocationRelativeTo(null);
    }

    public void setUpShoppingList(JFrame frame) {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 650);
        frame.getContentPane().setBackground(Light_Beige);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(Box.createVerticalStrut(40), BorderLayout.NORTH);
        frame.setLocationRelativeTo(null);
    }

    //Utilized in WelcomeScreenFrame
    public void styleWelcomeMessage(JLabel label) {
        label.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 1, 1, 1, Light_Gray),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        label.setOpaque(true); // Make the background color visible
        label.setHorizontalAlignment(SwingConstants.CENTER); // Center the text
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setMaximumSize(new Dimension(700, 350));
    }

    public void styleButtonPanel(JPanel panel) {
        // Set BoxLayout with X_AXIS
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        // Add spacing between components and panel border
        panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 0, 10)); // Top padding and left/right spacing
        // Set background color
        panel.setBackground(Background_Color);
        // Align components to the center of the panel
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void styleWelcomeButtons(JButton continueButton, JButton exitButton) {
        // Set uniform button size
        Dimension buttonSize = new Dimension(110, 40);
        continueButton.setPreferredSize(buttonSize);
        continueButton.setMaximumSize(buttonSize);
        continueButton.setMinimumSize(buttonSize);
        exitButton.setPreferredSize(buttonSize);
        exitButton.setMaximumSize(buttonSize);
        exitButton.setMinimumSize(buttonSize);

        // Style continueButton
        continueButton.setBackground(Orange);
        continueButton.setBorder(BorderFactory.createLineBorder(Background_Color, 2, false));
        continueButton.setFont(new Font("Century Gothic", Font.BOLD, 14));
        continueButton.setForeground(Background_Color);
        continueButton.setFocusPainted(false); // Remove focus outline

        // Style exit Button
        exitButton.setBackground(Background_Color);
        exitButton.setBorder(BorderFactory.createLineBorder(Orange, 2, false));
        exitButton.setFont(new Font("Century Gothic", Font.BOLD, 14));
        exitButton.setForeground(Orange);
        exitButton.setFocusPainted(false); // Remove focus outline

        // Add hover effect for continueButton
        continueButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                continueButton.setBackground(Orange.brighter()); // Lighter hover effect
            }
            public void mouseExited(MouseEvent evt) {
                continueButton.setBackground(Orange); // Default color
            }
        });

        // Add hover effect for exitButton
        exitButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                //exitButton.setBackground(new Color(255, 235, 200)); // Lighter hover effect
                exitButton.setBorder(BorderFactory.createLineBorder(Orange.darker(), 2, true));
                exitButton.setForeground(Orange.darker());
            }
            public void mouseExited(MouseEvent evt) {
                //exitButton.setBackground(Background_Color); // Default color
                exitButton.setBorder(BorderFactory.createLineBorder(Orange, 2, true));
                exitButton.setForeground(Orange);
            }
        });

        // Ensure buttons have consistent alignment and spacing in the panel
        continueButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void styleTitleLabel(JLabel label) {
        label.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        label.setForeground(Brown);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setVerticalTextPosition(JLabel.TOP);
    }

    public void styleCheckBoxPanel(JPanel panel, JFrame frame) {
        panel.setBackground(Background_Color);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE; // Prevent stretching
        frame.add(panel, gbc);
    }

    public void styleCheckBox(JCheckBox checkBox) {
        checkBox.setBackground(Background_Color);
        checkBox.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
        checkBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkBox.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                checkBox.setBackground(Light_Beige); // Lighter hover effect
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                checkBox.setBackground(Background_Color); // Default color
            }
        });
    }

    public void styleButton(JButton button, Color color) {
        button.setMaximumSize(null);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(color);
        button.setFont(new Font("Century Gothic", Font.BOLD, 14));
        button.setFocusPainted(false); // Remove focus outline
        button.setBorder(new MatteBorder(5, 10, 5, 10, color));
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(color.brighter()); // Lighter hover effect
                button.setBorder(new MatteBorder(5, 10, 5, 10, color.brighter()));
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(color); // Default color
                button.setBorder(new MatteBorder(5, 10, 5, 10, color));
            }
        });
    }

    public void styleEmptyListMessage(JLabel label) {
        label.setForeground(Color.red);
        label.setFont(new Font("Serif", Font.BOLD, 12));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void styleRecipeName(JLabel label) {
        label.setFont(new Font("Trebuchet MS", Font.PLAIN, 15));
        label.setForeground(Dark_Brown);
    }

    public void styleWorkingRecipesComboBoxPanel(JPanel panel) {
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setMaximumSize(new Dimension(300, 30));
        panel.setBackground(Background_Color);
    }

    public void styleWorkingRecipesPanel(JPanel panel) {
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Background_Color);
    }

    public void styleRecipeAdjustmentComboBoxPanel(JPanel panel) {
        panel.setBackground(Background_Color);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS)); // Change to BoxLayout for alignment control
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));
    }

    public void styleRecipeAdjustmentPanel(JPanel panel) {
        panel.setMaximumSize(new Dimension(650, 60));
        panel.setBackground(Background_Color);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void styleRecipeAdjustmentTextLabel(JLabel tl) {
        tl.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        tl.setForeground(Dark_Brown);
        tl.setHorizontalAlignment(SwingConstants.LEFT); // Align text inside the label
        tl.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public void styleRecipeAdjustmentComboBox(JComboBox<Integer> comboBox) {
        comboBox.setMaximumSize(new Dimension(100, 25));
        comboBox.setBorder(new EmptyBorder(0, 0, 0, 10));
    }

    public void styleRecipeAdjustmentButton(JButton button) {
        button.setMaximumSize(new Dimension(100, 25));
        button.setBackground(Muted_Teal);
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        button.setForeground(Dark_Brown);
        button.setFocusPainted(false); // Remove focus outline
        button.setBorder(BorderFactory.createLineBorder(Light_Gray, 2));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(Muted_Teal.brighter()); // Lighter hover effect
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(Muted_Teal); // Default color
            }
        });
    }

    public void styleTextArea(JTextArea ta) {
        ta.setPreferredSize(null);
        ta.setBackground(Background_Color);
        ta.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
        ta.setForeground(Brown);
        ta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        ta.setAlignmentX(Component.CENTER_ALIGNMENT);
        ta.setEditable(false);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
    }

    public void styleShoppingListTextArea(JTextArea textArea) {
        textArea.setPreferredSize(null);
        textArea.setBackground(Light_Beige);
        textArea.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        textArea.setForeground(Brown);
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        textArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
    }

    public void styleScrollPane(JScrollPane scrollPane) {
        scrollPane.setPreferredSize(new Dimension(650, 320));
        scrollPane.setMaximumSize(new Dimension(650, 340));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setBorder(null);
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
    }

    public void styleShoppingListScrollPane(JScrollPane scrollPane) {
        scrollPane.setPreferredSize(new Dimension(480, 520));
        scrollPane.setMaximumSize(new Dimension(480, 520));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setBorder(BorderFactory.createMatteBorder(20, 20, 0, 20, Light_Beige));
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
    }

    public void styleTimerRecipeArea(JTextArea textArea) {
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setMargin(new Insets(10, 10, 10, 10));
    }

    public void styleTimerLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(Color.BLUE);
    }

    public void styleTimerButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setPreferredSize(new Dimension(100, 30));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
    }
}
