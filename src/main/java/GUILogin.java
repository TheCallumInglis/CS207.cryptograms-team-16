import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GUILogin extends GUI {

    private Players players;
    private Player player;

    private JFrame frame;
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

        JButton top10Btn = new JButton("Display top 10");
        top10Btn.setSize(200, 50);
        top10Btn.setLocation(90, 200);
        top10Btn.addActionListener(e -> {
            ArrayList<Player> myTop;
            myTop =  players.top10Scores();

            for(int i=0; i<myTop.size(); i++) {
                // Build Layout
                JOptionPane.showMessageDialog(null, i+1 + ". " +" Name: " + myTop.get(i).getUsername() + "       Score: " + myTop.get(i).getCryptogramsCompleted());


            }

            frame.add(top10Btn);

            close();});



        // Quit
        quit = new JButton("Quit");
        quit.addActionListener(e -> {close(); System.exit(0);} );

        JPanel quitPnl = new JPanel(new GridLayout(2, 1));
        quitPnl.add(top10Btn);
        quitPnl.add(quit);


        contentPane.add(loginPnl, BorderLayout.NORTH);
        contentPane.add(quitPnl, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocation(200, 200);
        frame.setVisible(true);
    }


    void close() {
        frame.dispose();
    }
}
