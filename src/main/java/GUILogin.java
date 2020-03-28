import javax.swing.*;
import java.awt.*;

public class GUILogin extends GUI {

    private Players players;
    private Player player;

    private JFrame frame, top10Frame;
    private JButton loginBtn, newAccountBtn;
    private JButton quit;
    private JComboBox<String> usernameDropdown;
    private JTextField usernameTxt;

    GUILogin() {
        this.players = new Players();
        this.login();
    }

    void login() {
        close(frame);

        frame = new JFrame("Cryptograms | Login");
        Container contentPane = frame.getContentPane();


        // Let user login or create new account
        JLabel usernameLabelLogin = new JLabel("Login");
        Players players = new Players();
        usernameDropdown = new JComboBox<>(players.getAllUsernames());
        usernameDropdown.setSelectedIndex(0);

        loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> {new GUIGame(players.isPlayer((String) usernameDropdown.getSelectedItem())); close();});

        JLabel usernameLabelNew = new JLabel("New Account");
        usernameTxt = new JTextField(20);

        newAccountBtn = new JButton("Create");
        newAccountBtn.addActionListener(e -> {if (usernameTxt.getText().length() != 0) {new GUIGame(players.isPlayer(usernameTxt.getText())); close();}});

        // Build Layout
        JPanel loginPnl = new JPanel(new GridLayout(2, 3));

        loginPnl.add(usernameLabelLogin); // Existing account
        loginPnl.add(usernameDropdown);
        loginPnl.add(loginBtn);

        loginPnl.add(usernameLabelNew); // New Account
        loginPnl.add(usernameTxt);
        loginPnl.add(newAccountBtn);

        //Display top 10

        JButton top10Btn = new JButton("Display Scoreboard");

        // Quit
        quit = new JButton("Quit");
        quit.addActionListener(e -> {close(); System.exit(0);} );

        JPanel quitPnl = new JPanel(new GridLayout(2, 1));
        quitPnl.add(top10Btn);
        quitPnl.add(quit);


        contentPane.add(loginPnl, BorderLayout.NORTH);
        contentPane.add(quitPnl, BorderLayout.SOUTH);

        top10Btn.addActionListener(e -> this.top10Players());

        frame.pack();
        frame.setLocation(200, 200);
        frame.setVisible(true);
    }

    void top10Players() {
        top10Frame = new JFrame("Scoreboard");
        Container contentPane = top10Frame.getContentPane();

        // Build Layout
        JPanel top10Pnl = new JPanel(new GridLayout(12, 1));

        JPanel row = new JPanel(new GridLayout(1, 3));
        row.add(new JLabel("Position", SwingConstants.CENTER));
        row.add(new JLabel("Username", SwingConstants.CENTER));
        row.add(new JLabel("Score", SwingConstants.CENTER));
        top10Pnl.add(row);

        int index = 1;

        for (Player player:players.top10Scores()) {
            row = new JPanel(new GridLayout(1, 3));
            row.add(new JLabel(String.valueOf(index), SwingConstants.CENTER));
            row.add(new JLabel(player.getUsername(), SwingConstants.CENTER));
            row.add(new JLabel(String.valueOf(player.getCryptogramsCompleted()), SwingConstants.CENTER));
            top10Pnl.add(row);
            index++;
        }

        while (index < 10) {
            top10Pnl.add(new JPanel());
            index++;
        }

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> close(top10Frame));

        top10Pnl.add(closeBtn);


        contentPane.add(top10Pnl);

        top10Frame.pack();
        top10Frame.setLocation(500, 200);
        top10Frame.setVisible(true);
    }



    void close() {
        frame.dispose();
    }
}
