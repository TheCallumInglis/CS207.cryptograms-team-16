import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUIPlayer extends GUI {

    Player player;

    private JFrame playerStats;

    GUIPlayer(Player player) {
        this.player = player;

        System.out.println("\nYou are playing as: " + player.getUsername() + "\n");

        this.playerStats();
    }

    void playerStats() {
        playerStats = new JFrame("Player Statistics - " + player.getUsername());
        Container contentPane = playerStats.getContentPane();


        // @TODO Player stats here - Format Correctly

        JLabel playerName = new JLabel(player.getUsername());
        JLabel statsLbl = new JLabel(player.getStatistics());

        // Build Layout
        JPanel statsPnl = new JPanel(new GridLayout(2, 1));
        statsPnl.add(playerName);
        statsPnl.add(statsLbl);

        contentPane.add(statsPnl);

        playerStats.pack();
        playerStats.setLocation(500, 200);
        playerStats.setVisible(true);
    }

}
