import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.util.ArrayList;
import java.util.HashSet;

public class MainDisplay {
    private JFrame parentFrame;
    private Container cp;
    private ArrayList<JComboBox> characterComboBoxes = new ArrayList<JComboBox>();
    private Random randint = new Random();

    public MainDisplay(JFrame parentFrame, Container container) {
        this.parentFrame = parentFrame;
        this.cp = container;
        Initialize_MainMenu_Items();
    }

    public void Initialize_MainMenu_Items() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Main.WHITE_COLOR, 3),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)));
        mainPanel.setBackground(Main.PANEL_BG);
        // Title
        JLabel welcomeLabel = new JLabel("Welcome", SwingConstants.CENTER);
        welcomeLabel.setFont(Main.TITLE_FONT);
        welcomeLabel.setForeground(Main.WHITE_COLOR);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 15, 20)); // 4 rows, spacing 10px
        buttonPanel.setBackground(Main.PANEL_BG);
        JButton playBtn = new createStyledButton("Play");
        playBtn.addActionListener(event -> showPlayerSettingsPanel(mainPanel, buttonPanel));
        JButton loadBtn = new createStyledButton("Load");
        JButton settingsBtn = new createStyledButton("Settings");
        JButton exitBtn = new createStyledButton("Exit");
        // Add buttons
        buttonPanel.add(playBtn);
        buttonPanel.add(loadBtn);
        buttonPanel.add(settingsBtn);
        buttonPanel.add(exitBtn);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        // add
        cp.add(mainPanel);
    }

    public class createStyledButton extends JButton {
        public String text;

        public createStyledButton(String text) {
            this.text = text;
            setText(this.text);
            setFont(Main.BASIC_FONT);
            setFocusPainted(false);
            setBorder(BorderFactory.createLineBorder(Main.WHITE_COLOR, 2));
        }
    }

    public void showPlayerSettingsPanel(JPanel mainPanel, JPanel buttonPanel) {
        mainPanel.removeAll();
        mainPanel.revalidate();
        mainPanel.repaint();
        buttonPanel.removeAll();
        buttonPanel.revalidate();
        buttonPanel.repaint();
        characterComboBoxes.clear();
        // title
        JLabel playerLabel = new JLabel("Player Configuration", SwingConstants.CENTER);
        playerLabel.setFont(Main.TITLE_FONT);
        playerLabel.setForeground(Main.WHITE_COLOR);
        playerLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(playerLabel, BorderLayout.NORTH);
        // content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(Main.PANEL_BG);
        // ComboBox layout
        JPanel comboBoxPanel = createPlayerSelectionPanel();
        contentPanel.add(comboBoxPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel);
        // Name input panel with scroll
        JPanel nameInputPanel = new JPanel();
        nameInputPanel.setLayout(new BoxLayout(nameInputPanel, BoxLayout.Y_AXIS));
        nameInputPanel.setBackground(Main.PANEL_BG);
        JScrollPane scrollPane = new JScrollPane(nameInputPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setPreferredSize(new Dimension(500, 200));
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Main.WHITE_COLOR, 2), 
            "Player Details", 
            0, 0, Main.BASIC_FONT, Main.BUTTON_COLOR));
        // Get combo boxes from the panel
        JComboBox<Integer> humanPlayers = (JComboBox<Integer>) comboBoxPanel.getComponent(1);
        JComboBox<Integer> cpuPlayers = (JComboBox<Integer>) comboBoxPanel.getComponent(3);
        // Add listeners
        humanPlayers.addActionListener(evt -> updateNameInputs(humanPlayers, cpuPlayers, nameInputPanel));
        cpuPlayers.addActionListener(evt -> updateNameInputs(humanPlayers, cpuPlayers, nameInputPanel));
        // Initialize with default values
        updateNameInputs(humanPlayers, cpuPlayers, nameInputPanel);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        // Button panel
        JPanel buttonPanel1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel1.setBackground(Main.PANEL_BG);
        JButton backBtn = new createStyledButton("Back");
        JButton submitBtn = new createStyledButton("Start Game");
        backBtn.addActionListener(e -> {
            cp.removeAll();
            Initialize_MainMenu_Items();
            cp.revalidate();
            cp.repaint();
        });
        
        submitBtn.addActionListener(event -> {
            JComboBox<Integer>[] boxes = new JComboBox[]{humanPlayers, cpuPlayers};
            if (validateComboBoxes(boxes) && validateCharacterSelection()) {
                JOptionPane.showMessageDialog(parentFrame, "Game starting with selected players!", "Success", JOptionPane.INFORMATION_MESSAGE);
                cp.removeAll();
                cp.revalidate();
                cp.repaint();
                GameDisplay game_display = new GameDisplay(this.parentFrame, this.cp);
            }
        });
        buttonPanel.add(backBtn);
        buttonPanel.add(submitBtn);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public JPanel createPlayerSelectionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Main.PANEL_BG);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Main.WHITE_COLOR, 2), 
            "Player Count", 
            0, 0, Main.BASIC_FONT, Main.WHITE_COLOR));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        Integer[] amounts = {0, 1, 2, 3, 4, 5, 6, 7, 8};
        // amount of players
        // Human players
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel humanLabel = new JLabel("Human Players:");
        humanLabel.setFont(Main.BASIC_FONT);
        humanLabel.setForeground(Main.WHITE_COLOR);
        panel.add(humanLabel, gbc);
        gbc.gridx = 2;
        JComboBox<Integer> humanPlayers = new JComboBox<>(amounts);
        humanPlayers.setFont(Main.BASIC_FONT);
        humanPlayers.setPreferredSize(new Dimension(80, 30));
        panel.add(humanPlayers, gbc);
        // CPU players
        gbc.gridx = 3; gbc.gridy = 0;
        JLabel cpuLabel = new JLabel("CPU Players:");
        cpuLabel.setFont(Main.BASIC_FONT);
        cpuLabel.setForeground(Main.WHITE_COLOR);
        panel.add(cpuLabel, gbc);
        gbc.gridx = 4;
        JComboBox<Integer> cpuPlayers = new JComboBox<>(amounts);
        cpuPlayers.setFont(Main.BASIC_FONT);
        cpuPlayers.setPreferredSize(new Dimension(80, 30));
        panel.add(cpuPlayers, gbc);
        return panel;
    }

    public void updateNameInputs(JComboBox<Integer> humanPlayers, JComboBox<Integer> cpuPlayers, JPanel namePanel) {
        namePanel.removeAll();
        characterComboBoxes.clear();
        int totalHuman = (Integer) humanPlayers.getSelectedItem();
        int totalCPU = (Integer) cpuPlayers.getSelectedItem();
        String[] characters = {"Penguin", "Scottie Dog", "Rubber Ducky", "T. Rex", "Cat", "Battleship", "Race Car", "Top Hat"};
        Random random = new Random();
        HashSet<Integer> usedIndices = new HashSet<>();
        // Add human players
        for (int i = 1; i <= totalHuman; i++) {
            JPanel playerPanel = createPlayerPanel("Human " + i, "Player " + i, characters, random, usedIndices);
            namePanel.add(playerPanel);
            namePanel.add(Box.createVerticalStrut(10));
        }
        // Add CPU players
        for (int i = 1; i <= totalCPU; i++) {
            JPanel playerPanel = createPlayerPanel("CPU " + i, "CPU " + i, characters, random, usedIndices);
            namePanel.add(playerPanel);
            if (i < totalCPU) namePanel.add(Box.createVerticalStrut(10));
        }
        namePanel.revalidate();
        namePanel.repaint();
    }

    public Boolean validateComboBoxes(JComboBox<Integer>[] comboBoxes) {
        int sum = 0;
        for (JComboBox<Integer> comboBox : comboBoxes) {
            Integer value = (Integer) comboBox.getSelectedItem();
            if (value != null) sum += value;
        }
        if (sum == 0) {
            showErrorDialog("Player count cannot be 0!\nPlease select at least one player.");
            return false;
        } else if (sum > 8) {
            showErrorDialog("Too many players!\nMaximum of 8 players allowed.");
            return false;
        }
        return true;
    }

    private JPanel createPlayerPanel(String labelText, String defaultName, String[] characters, Random random, HashSet<Integer> usedIndices) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Main.WHITE_COLOR, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(new Color(60, 63, 65));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        // Player label
        JLabel playerLabel = new JLabel(labelText);
        playerLabel.setFont(Main.BASIC_FONT);
        playerLabel.setForeground(Main.WHITE_COLOR);
        playerLabel.setPreferredSize(new Dimension(120, 25));
        // Name field
        JTextField nameField = new JTextField(defaultName);
        nameField.setFont(Main.BASIC_FONT);
        nameField.setPreferredSize(new Dimension(150, 30));
        nameField.setMaximumSize(new Dimension(150, 30));
        // Character selection
        JLabel charLabel = new JLabel("Character:");
        charLabel.setFont(Main.BASIC_FONT);
        charLabel.setForeground(Main.WHITE_COLOR);
        charLabel.setPreferredSize(new Dimension(80, 25));
        JComboBox<String> characterCombo = new JComboBox<>(characters);
        characterCombo.setFont(Main.BASIC_FONT);
        characterCombo.setPreferredSize(new Dimension(160, 30));
        characterCombo.setMaximumSize(new Dimension(160, 30));
        // Select unique random character
        int randomIndex;
        do {
            randomIndex = random.nextInt(characters.length);
        } while (usedIndices.contains(randomIndex) && usedIndices.size() < characters.length);
        characterCombo.setSelectedIndex(randomIndex);
        usedIndices.add(randomIndex);
        characterComboBoxes.add(characterCombo);
        panel.add(playerLabel);
        panel.add(Box.createHorizontalStrut(15));
        panel.add(nameField);
        panel.add(Box.createHorizontalStrut(15));
        panel.add(charLabel);
        panel.add(Box.createHorizontalStrut(10));
        panel.add(characterCombo);
        panel.add(Box.createHorizontalGlue());
        return panel;
    }

    private boolean validateCharacterSelection() {
        HashSet<String> selectedCharacters = new HashSet<>();
        for (JComboBox<String> combo : characterComboBoxes) {
            String selected = (String) combo.getSelectedItem();
            if (selectedCharacters.contains(selected)) {
                showErrorDialog("Duplicate characters detected!\nEach player must have a unique character.");
                return false;
            }
            selectedCharacters.add(selected);
        }
        return true;
    }

    public void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(parentFrame, message, "Validation Error", JOptionPane.WARNING_MESSAGE);
    }
}