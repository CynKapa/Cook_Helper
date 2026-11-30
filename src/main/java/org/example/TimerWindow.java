package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class TimerWindow {
    private static JFrame frame; //το κυριο παραθυρο της εφαρμογης
    private static JTextArea recipeArea; //χωρος εμφανισης των οδηγιων συνταγων
    private static JLabel timerLabel; //Ετικετα που εμφανιζει τον χρονομετρο
    private static JButton resumeButton; // Κουμπια ελεγχου
    private static JButton pauseButton;
    private static JButton skipButton;
    private static JButton continueButton;
    private static List<String> recipeLines; //Λίστα με τις γραμμές της συνταγής που φορτώθηκαν.
    private static int currentLineIndex = 0; //Ο δείκτης που καθορίζει τη θέση της τρέχουσας γραμμής στη συνταγή

    private final static UIManager uiManager = new UIManager();

    //Constructor
    public TimerWindow(File file) {
        createAndShowGUI(file);
    }

    // Χρονόμετρο και σχετικές μεταβλητές
    private static Countdown currentCountdown;
    //private static boolean isPaused = false;

    // Interface για το χρονόμετρο
    private interface Countdown {
        void start();
        void stop();
        void pause();
        void resume();
        long secondsRemaining(); //Υπολογισμο υπολειπόμενου χρόνου
        void addNotifier(Notifier notifier); //ειδοποίηση στο τέλος
        String getName();
    }

    // Interface για ειδοποιήσεις ολοκλήρωσης
    private interface Notifier {
        void finished(Countdown c);
    }

    // Υλοποίηση χρονομέτρου
    private static class CountdownImpl implements Countdown {
        private long remainingSeconds;
        private final String name;
        private Timer timer;
        private List<Notifier> notifiers;
        private boolean isRunning;
        private boolean isPaused = false;

        public CountdownImpl(String name, long seconds) {
            this.name = name;
            this.remainingSeconds = seconds;
            this.notifiers = new ArrayList<>();
            this.isRunning = false; // Αρχικη κατασταση μη ενεργη μεχρι να εντοπιστει καποια μορφη χρονου στην συνταγη
        }

        @Override
        public void start() { //Εκκινηση του χρονομετρου
            if (isRunning || isPaused) return;

            isRunning = true;
            timer = new Timer();
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {//Timer που εκτελειται καθε ενα δευτερολεπτο
                    if (!isPaused) {
                        remainingSeconds--;
                        updateTimerLabel();//Ενημερωνει την ετικετα χρονομετρου

                        if (remainingSeconds <= 0) {//Αν ο χρονος ολοκληρωθει ειδοποιει τους Notifier και σταματα
                            stop();
                            notifyFinished();
                        }
                    }
                }
            }, 1000, 1000);
        }

        @Override
        public void stop() {//Ακυρωνει το Timer
            if (timer != null) {
                timer.cancel();
            }
            isRunning = false;//Θετει το χρονομετρο σε μη ενεργη κατασταση
        }

        @Override
        public void pause() {
            if (isRunning) {
                isPaused = true;//Εμποδιζουμε την αντιστροφη μετρηση
            }
        }

        @Override
        public void resume() {
            if (isPaused) {
                isPaused = false;//Επαναφερουμε την αντιστροφη μετρηση
            }
        }

        @Override
        public long secondsRemaining() {
            return remainingSeconds;
        }

        @Override
        public void addNotifier(Notifier notifier) {
            notifiers.add(notifier);
        }

        @Override
        public String getName() {
            return name;
        }

        private void notifyFinished() {
            SwingUtilities.invokeLater(() -> {
                timerLabel.setText("00:00");
                for (Notifier notifier : notifiers) {
                    notifier.finished(this);
                }
            });
        }
    }

    private static void createAndShowGUI(File file) {//Μεθοδος υπευθυνη για την διαδικασια δημιουργιας του παραθυρου
        frame = new JFrame("Enhanced Recipe Timer");
        uiManager.setUpFrame(frame);
        setupMainPanel();//Ρυθμιση για το που θα εμφανιστουν τα στοιχεια της εφαρμογης
        loadRecipeFile(file.getAbsolutePath());
        frame.setVisible(true);
    }

    private static void setupMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Περιοχή συνταγής
        setupRecipeArea(mainPanel);

        // Panel χρονομέτρου
        setupTimerPanel(mainPanel);

        // Panel κουμπιών
        setupButtonPanel(mainPanel);

        frame.add(mainPanel);
    }

    private static void setupRecipeArea(JPanel mainPanel) {
        recipeArea = new JTextArea();
        uiManager.styleTimerRecipeArea(recipeArea);
        mainPanel.add(new JScrollPane(recipeArea), BorderLayout.CENTER);
    }

    private static void setupTimerPanel(JPanel mainPanel) {
        JPanel timerPanel = new JPanel(new FlowLayout());
        timerLabel = new JLabel("00:00", SwingConstants.CENTER);
        uiManager.styleTimerLabel(timerLabel);
        timerPanel.add(timerLabel);
        mainPanel.add(timerPanel, BorderLayout.NORTH);
    }

    private static void setupButtonPanel(JPanel mainPanel) {
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Δημιουργία κουμπιών
        resumeButton = new JButton("Resume");
        pauseButton = new JButton("Pause");
        skipButton = new JButton("Skip");
        continueButton = new JButton("Continue");

        // Styling κουμπιών
        uiManager.styleTimerButton(resumeButton, uiManager.getBlue());
        uiManager.styleTimerButton(pauseButton, uiManager.getDeepOrange());
        uiManager.styleTimerButton(skipButton, uiManager.getRed());
        uiManager.styleTimerButton(continueButton, uiManager.getCyan());

        // Αρχική κατάσταση κουμπιών
        resumeButton.setEnabled(false);
        pauseButton.setEnabled(false);
        skipButton.setEnabled(false);
        continueButton.setEnabled(false);

        // Προσθήκη listeners
        resumeButton.addActionListener(e -> resumeTimer());
        pauseButton.addActionListener(e -> pauseTimer());
        skipButton.addActionListener(e -> skipStep());
        continueButton.addActionListener(e -> continueToNextStep());

        // Προσθήκη κουμπιών στο panel
        buttonPanel.add(resumeButton);
        buttonPanel.add(pauseButton);
        buttonPanel.add(skipButton);
        buttonPanel.add(continueButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private static void loadRecipeFile(String fileName) {
        recipeLines = new ArrayList<>();
        StringBuilder currentStep = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {//Φορτωνεται το περιεχομενο του αρχειου γραμμη προς γραμμη
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    if (!currentStep.isEmpty()) {
                        recipeLines.add(currentStep.toString().trim());//Καθε μη κενη γραμμη προστιθεται στο currentStep
                        currentStep = new StringBuilder();
                    }
                } else {
                    //Όταν συνανταται κενη γραμμη το τρεχον βημα αποθηκευεται στην λιστα recipeLines και το currentStep μηδενιζεται
                    if (!currentStep.isEmpty()) {
                        currentStep.append("\n");
                    }
                    currentStep.append(line);
                }
            }
            if (!currentStep.isEmpty()) {
                recipeLines.add(currentStep.toString().trim());
            }

            currentLineIndex = 0;
            displayCurrentLine();//Στη συνεχει καλειται η μεθοδος displayCurrentLine για να εμφανιστει η τρεχουσα γραμμη της συνταγης
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame,
                    "Error loading recipe: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void displayCurrentLine() {//H λειτουργικοτητα αυτης της μεθοδου είναι να ελεγχει αν υπαρχουν ακομα βηματα στην συνταγη
        if (currentLineIndex < recipeLines.size()) {
            String line = recipeLines.get(currentLineIndex);
            processRecipeLine(line);// Αν υπαρχουν ανακταται η γραμμη γραμμη από την λιστα και καλειται η μεθοδος processRecipeLine για την καταλληλη επεξεργασια
        } else {
            recipeArea.setText("Recipe complete!");//Αν δεν βρεθουν αλλα βηματα τοτε εμφανιζεται το μηνυμα Recipe complete!  και απενεργοποιουνται τα κουμπια ελεγχου.
            disableAllControls();
        }
    }

    private static void processRecipeLine(String line) {
        if (line.trim().isEmpty()) {
            recipeArea.setText("Press Continue to proceed to next step...");
            enableContinueOnly();
            return;
        }

        String displayLine = formatLine(line);//χρησιμοποιουμε την μεθοδο formatLine για να αφαιρεσουμε ορισμενα συμβολα από την γραμμη της συνταγης
        recipeArea.setText(displayLine);

        if (line.contains("~{") && line.contains("%minutes}")) {//Ελεγχουμε αν η γραμμη περιλαμβανει τις ενδειξεις ~{ και %minutes}
            try {
                int startIndex = line.indexOf("~{") + 2;
                int endIndex = line.indexOf("%minutes}");
                String timeString = line.substring(startIndex, endIndex).trim();
                long minutes = Long.parseLong(timeString);//Αν ναι εξαγει την τιμη
                startNewTimer(minutes * 60);//Καλουμε την μεθοδο startNewTimer για να ξεκινησει το χρονομετρο
                enableTimerControls();//Ενεργοποιουμε τα κουμπια
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame,
                        "Invalid time format in recipe",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            enableContinueOnly();
        }
    }

    private static String formatLine(String line) {
        if (line == null) return "";
        return line.replaceAll("[@#{}%~]", " ").trim();
    }

    private static void startNewTimer(long seconds) {
        if (currentCountdown != null) {
            currentCountdown.stop();
        }

        currentCountdown = new CountdownImpl("Recipe Timer", seconds);
        currentCountdown.addNotifier(c -> {
            JOptionPane.showMessageDialog(frame, "Time's up for current step!");
            enableControls();
        });

        updateTimerLabel();
        enableTimerControls();
        currentCountdown.start();
    }

    private static void updateTimerLabel() {
        if (currentCountdown != null) {
            long remaining = currentCountdown.secondsRemaining();
            long minutes = remaining / 60;
            long seconds = remaining % 60;
            SwingUtilities.invokeLater(() ->
                    timerLabel.setText(String.format("%02d:%02d", minutes, seconds)));
        } else {
            timerLabel.setText("00:00");
        }
    }

    private static void resumeTimer() {
        if (currentCountdown != null) {
            currentCountdown.resume();
            resumeButton.setEnabled(false);
            pauseButton.setEnabled(true);
        }
    }

    private static void pauseTimer() {
        if (currentCountdown != null) {
            currentCountdown.pause();
            resumeButton.setEnabled(true);
            pauseButton.setEnabled(false);
        }
    }

    private static void skipStep() {
        if (currentCountdown != null) {
            currentCountdown.stop();
            currentCountdown = null;
            timerLabel.setText("00:00"); // Reset timer display
        }

        if (currentLineIndex < recipeLines.size() - 1) {
            currentLineIndex++;
            displayCurrentLine();
        } else {
            recipeArea.setText("Recipe complete!");
            disableAllControls();
        }
    }

    private static void continueToNextStep() {
        if (currentCountdown != null) {
            currentCountdown.stop();
            currentCountdown = null;
            timerLabel.setText("00:00"); // Reset timer display
        }

        if (currentLineIndex < recipeLines.size() - 1) {
            currentLineIndex++;
            displayCurrentLine();
        } else {
            recipeArea.setText("Recipe complete!");
            disableAllControls();
        }
    }

    private static void enableTimerControls() {
        resumeButton.setEnabled(false);
        pauseButton.setEnabled(true);
        skipButton.setEnabled(true);
        continueButton.setEnabled(false);
    }

    private static void enableContinueOnly() {
        resumeButton.setEnabled(false);
        pauseButton.setEnabled(false);
        skipButton.setEnabled(false);
        continueButton.setEnabled(true);
    }

    private static void disableAllControls() {
        resumeButton.setEnabled(false);
        pauseButton.setEnabled(false);
        skipButton.setEnabled(false);
        continueButton.setEnabled(false);
    }

    private static void enableControls() {
        if (currentCountdown != null) {
            resumeButton.setEnabled(false);
            pauseButton.setEnabled(true);
            skipButton.setEnabled(true);
            continueButton.setEnabled(false);
        } else {
            enableContinueOnly();
        }
    }
}