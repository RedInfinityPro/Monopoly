import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.util.ArrayList;
import java.util.HashSet;

public class GameDisplay {
    private Random random_number = new Random();
    private JFrame parentFrame;
    private Container cp;
    private Random randint = new Random();
    // money colors
    public static final Color MONEY_COLOR_100 = new Color(255,215,0);
    public static final Color MONEY_COLOR_50 = new Color(0,255,255);
    public static final Color MONEY_COLOR_20 = new Color(-0,128,128);
    public static final Color MONEY_COLOR_10 = new Color(255,255,0);
    public static final Color MONEY_COLOR_5 = new Color(255,192,203);
    public static final Color MONEY_COLOR_2 = new Color(218,165,32);
    public static final Color MONEY_COLOR_1 = new Color(255, 255, 225);
    // card colors
    public static final Color CHANCE_COLOR = new Color(255,69,0);
    public static final Color COMMUNITY_CHESS_COLOR = new Color(255,255,0);

    public GameDisplay(JFrame parentFrame, Container container) {
        this.parentFrame = parentFrame;
        this.cp = container;
        Initialize_GameDisplay_Items();
    }

    public void Initialize_GameDisplay_Items() {
        JPanel gamePanel = new JPanel(new BorderLayout(15, 15));
        gamePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Main.WHITE_COLOR, 3),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)));
        gamePanel.setBackground(Main.PANEL_BG);
        // player information
        JPanel playerInformation_Panel = new JPanel();
        playerInformation_Panel.setLayout(new BoxLayout(playerInformation_Panel, BoxLayout.X_AXIS));
        playerInformation_Panel.setBackground(Main.PANEL_BG);
        gamePanel.add(playerInformation_Panel, BorderLayout.SOUTH);
         // display properties
        JPanel playerproperties_Panel = new JPanel();
        playerproperties_Panel.setLayout(new BoxLayout(playerproperties_Panel, BoxLayout.X_AXIS));
        playerproperties_Panel.setBackground(Main.PANEL_BG);
        JScrollPane playerproperties_scrollPane = new JScrollPane(playerproperties_Panel);
        playerproperties_scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        playerproperties_scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        playerproperties_scrollPane.setPreferredSize(new Dimension(500, 100));
        playerproperties_scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Main.WHITE_COLOR, 2), 
            "Player Properties", 
            0, 0, Main.BASIC_FONT, Main.BUTTON_COLOR));
        // --- add properties
        PropertiesReturn(playerproperties_Panel, 2, new Color(randint.nextInt(255), randint.nextInt(255), randint.nextInt(255)), "Test");
        playerInformation_Panel.add(playerproperties_scrollPane);
        // display cards
        JPanel playerCard_Panel = new JPanel();
        playerCard_Panel.setLayout(new BoxLayout(playerCard_Panel, BoxLayout.X_AXIS));
        playerCard_Panel.setBackground(Main.PANEL_BG);
        JScrollPane playerCard_scrollPane = new JScrollPane(playerCard_Panel);
        playerCard_scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        playerCard_scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        playerCard_scrollPane.setPreferredSize(new Dimension(500, 100));
        playerCard_scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Main.WHITE_COLOR, 2), 
            "Player Cards", 
            0, 0, Main.BASIC_FONT, Main.BUTTON_COLOR));
        // --- add cards
        CardReturn(playerCard_Panel, 1, "Chance");
        CardReturn(playerCard_Panel, 1, "Community Chest");
        playerInformation_Panel.add(playerCard_scrollPane);
        // diplay money
        JPanel playerMoney_Panel = new JPanel();
        playerMoney_Panel.setLayout(new BoxLayout(playerMoney_Panel, BoxLayout.X_AXIS));
        playerMoney_Panel.setBackground(Main.PANEL_BG);
        JScrollPane playerMoney_scrollPane = new JScrollPane(playerMoney_Panel);
        playerMoney_scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        playerMoney_scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        playerMoney_scrollPane.setPreferredSize(new Dimension(500, 100));
        playerMoney_scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Main.WHITE_COLOR, 2), 
            "Player Money", 
            0, 0, Main.BASIC_FONT, Main.BUTTON_COLOR));
        // --- add money
        BankReturn(playerMoney_Panel, 5, 1.00);
        BankReturn(playerMoney_Panel, 1, 5.00);
        BankReturn(playerMoney_Panel, 2, 10.00);
        BankReturn(playerMoney_Panel, 1, 20.00);
        BankReturn(playerMoney_Panel, 1, 50.00);
        BankReturn(playerMoney_Panel, 14, 100.00);
        playerMoney_Panel.add(Box.createHorizontalStrut(10));
        playerInformation_Panel.add(playerMoney_scrollPane);
        // add
        cp.add(gamePanel);
    }

    public JButton PopulateMoneyPanel(Double value) {
        JButton bill_Button = new JButton();
        bill_Button.setPreferredSize(new Dimension(100, 50));
        bill_Button.setBorder(BorderFactory.createLineBorder(Main.PANEL_BG, 4));
        // get background
        if (value == 1.00) {
            bill_Button.setBackground(MONEY_COLOR_1);
        } else if (value == 2.00) {
            bill_Button.setBackground(MONEY_COLOR_2);
        } else if (value == 5.00) {
            bill_Button.setBackground(MONEY_COLOR_5);
        } else if (value == 10.00) {
            bill_Button.setBackground(MONEY_COLOR_10);
        } else if (value == 20.00) {
            bill_Button.setBackground(MONEY_COLOR_20);
        } else if (value == 50.00) {
            bill_Button.setBackground(MONEY_COLOR_50);
        } else if (value == 100.00) {
            bill_Button.setBackground(MONEY_COLOR_100);
        }
        // Label styling
        JLabel value_Label = new JLabel(String.format(" $%.2f ", value), SwingConstants.CENTER);
        value_Label.setFont(new Font("Arial Black", Font.BOLD, 11));
        value_Label.setForeground(Color.BLACK);
        bill_Button.add(value_Label, BorderLayout.CENTER);
        return bill_Button;
    }
    
    public JButton PopulateCardPanel(String title) {
        Random random_choice = new Random();
        String about = "";
        ArrayList<String> chance_cards = new ArrayList<>();
        chance_cards.add("Advance to 'Go'.");
        chance_cards.add("Advance to LOCATION. If you pass Go, collect $200.");
        chance_cards.add("Advance token to the nearest UTILITY. If unowned, you may buy it from the Bank. If owned, throw dice and pay owner a total 10 times the amount thrown.");
        chance_cards.add("Advance to the nearest TRANSPERTATION. If unowned, you may buy it from the Bank. If owned, pay owner twice the rent to which they are otherwise entitled. If TRANSPERTATION is unowned, you may buy it from the Bank");
        chance_cards.add("Bank pays you dividend of $50.");
        chance_cards.add("Get out of Jail Free. This card may be kept until needed, or traded/sold.");
        chance_cards.add("Go Back Three Spaces");
        chance_cards.add("Go to Jail. Go directly to Jail. Do not pass GO, do not collect $200.");
        chance_cards.add("Make general repairs on all your property: For each house pay $25, For each hotel pay $100.");
        chance_cards.add("Take a trip to using TRANSPERTATION."); 
        chance_cards.add("You have been elected Chairman of the Board. Pay each player $50.");
        chance_cards.add("Your building and loan matures. Receive $150");
        ArrayList<String> community_chess_cards = new ArrayList<>();
        community_chess_cards.add("Advance to 'Go'.");
        community_chess_cards.add("Bank error in your favor. Collect $200.");
        community_chess_cards.add("Doctor's fees. Pay $50.");
        community_chess_cards.add("From sale of stock you get $50.");
        community_chess_cards.add("Get Out of Jail Free.");
        community_chess_cards.add("Go to Jail. Go directly to jail. Do not pass Go, Do not collect $200.");
        community_chess_cards.add("Grand Opera Night. Collect $50 from every player for opening night seats.");
        community_chess_cards.add("Holiday Fund matures. Receive $100.");
        community_chess_cards.add("Income tax refund. Collect $20.");
        community_chess_cards.add("It is your birthday. Collect $10 from every player."); 
        community_chess_cards.add("Life insurance matures Collect $100");
        community_chess_cards.add("Hospital Fees. Pay $50.");
        community_chess_cards.add("School fees. Pay $50.");
        community_chess_cards.add("Receive $25 consultancy fee.");
        community_chess_cards.add("You are assessed for street repairs: Pay $40 per house and $115 per hotel you own.");
        community_chess_cards.add("You have won second prize in a beauty contest. Collect $10.");
        community_chess_cards.add("You inherit $100.");
        // --->
        JButton card_Button = new JButton();
        card_Button.setLayout(new BorderLayout()); // Allows NORTH and SOUTH labels
        card_Button.setBorder(BorderFactory.createLineBorder(Main.PANEL_BG, 4));
        // get background
        if (title.equals("Chance")) {
            card_Button.setBackground(CHANCE_COLOR);
            about = chance_cards.get(random_choice.nextInt(chance_cards.size()));
        } else if (title.equals("Community Chest")) {
            card_Button.setBackground(COMMUNITY_CHESS_COLOR);
            about = chance_cards.get(random_choice.nextInt(community_chess_cards.size()));
        }
        card_Button.setFocusPainted(false);
        // Label title
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial Black", Font.BOLD, 11));
        titleLabel.setForeground(Color.BLACK);
        card_Button.add(titleLabel, BorderLayout.NORTH);
        // Label value
        JLabel about_Label = new JLabel(about, SwingConstants.CENTER);
        about_Label.setFont(new Font("Arial Black", Font.PLAIN, 8));
        about_Label.setForeground(Color.BLACK);
        card_Button.add(about_Label, BorderLayout.SOUTH);
        // Let Swing determine size based on content
        card_Button.setPreferredSize(null);
        card_Button.setMinimumSize(new Dimension(80, 50));
        return card_Button;
    }

    public JButton PopulatePropertiesPanel(Color color, String title, Double original_cost) {
        Random random_number = new Random();
        JButton properties_Button = new JButton();
        properties_Button.setLayout(new BorderLayout()); // NORTH, CENTER, SOUTH
        properties_Button.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 4));
        properties_Button.setBackground(color);
        properties_Button.setFocusPainted(false);
        // Label title
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial Black", Font.BOLD, 11));
        titleLabel.setForeground(Color.BLACK);
        properties_Button.add(titleLabel, BorderLayout.NORTH);
        // CALCULATIONS
        double mortgage_cost = original_cost / 2;
        double house_cost = original_cost * 0.5;
        double hotel_cost = house_cost;
        // rent multipliers
        Double multiplier1 = 0.01 + (1.99 - 0.01) * random_number.nextDouble();
        Double multiplier2 = multiplier1 + (2.99 - multiplier1) * random_number.nextDouble();
        Double multiplier3 = multiplier2 + (3.99 - multiplier2) * random_number.nextDouble();
        Double multiplier4 = multiplier3 + (4.99 - multiplier3) * random_number.nextDouble();
        Double multiplier5 = multiplier4 + (5.99 - multiplier4) * random_number.nextDouble();
        Double[] rentMultipliers = {multiplier1, multiplier2, multiplier3, multiplier4, multiplier5};
        Double base_rent = original_cost * 0.1;
        // Base rent label
        JLabel valueLabel = new JLabel(String.format("Base Rent: $%.2f", base_rent), SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial Black", Font.PLAIN, 11));
        valueLabel.setForeground(Color.BLACK);
        properties_Button.add(valueLabel, BorderLayout.SOUTH);
        // Center panel with vertical layout
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        // Rent with houses
        for (int i = 1; i <= 4; i++) {
            double rent = base_rent * rentMultipliers[i - 1];
            JLabel rentLabel = new JLabel(String.format("With %d House%s: $%.2f", i, (i > 1 ? "s" : ""), rent));
            rentLabel.setFont(new Font("Arial", Font.PLAIN, 10));
            centerPanel.add(rentLabel);
        }
        // Hotel rent
        double hotel_rent = base_rent * rentMultipliers[4];
        JLabel hotelLabel = new JLabel(String.format(
            "<html>With HOTEL: $%.2f<br>Mortgage Value: $%.2f<br>House Cost: $%.2f each<br>Hotel: $%.2f + 4 houses</html>",
            hotel_rent, mortgage_cost, house_cost, hotel_cost
        ));
        hotelLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        centerPanel.add(Box.createVerticalStrut(5));
        centerPanel.add(hotelLabel);
        // Ownership bonus
        JLabel bonusLabel = new JLabel(
            "<html>If a player owns ALL lots of any color group,<br>" +
            "rent is doubled on unimproved lots in that group.</html>"
        );
        bonusLabel.setFont(new Font("Arial", Font.ITALIC, 9));
        bonusLabel.setForeground(Color.DARK_GRAY);
        centerPanel.add(Box.createVerticalStrut(5));
        centerPanel.add(bonusLabel);
        properties_Button.add(centerPanel, BorderLayout.CENTER);
        // Dynamic sizing
        properties_Button.setPreferredSize(null);
        properties_Button.setMinimumSize(new Dimension(120, 80));
        return properties_Button;
    }

    public JPanel BankReturn(JPanel playerMoney_Panel, Integer amount, Double noteValue) {
        for (int i = 0; i < amount; i++) {
            playerMoney_Panel.add(PopulateMoneyPanel(noteValue));
        }
        return playerMoney_Panel;
    }

    public JPanel CardReturn(JPanel playerCard_Panel, Integer amount, String text) {
        for (int i = 0; i < amount; i++) {
            playerCard_Panel.add(PopulateCardPanel(text));
        }
        return playerCard_Panel;
    }

    public JPanel PropertiesReturn(JPanel playerproperties_Panel, Integer amount, Color color, String title) {
        for (int i = 0; i < amount; i++) {
            Double origional_cost = 0.01 + (99.99 - 0.01) * random_number.nextDouble();
            playerproperties_Panel.add(PopulatePropertiesPanel(color, title, origional_cost));
        }
        return playerproperties_Panel;
    }
}