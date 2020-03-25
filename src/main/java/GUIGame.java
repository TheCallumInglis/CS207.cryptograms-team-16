import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

public class GUIGame extends GUI implements ActionListener {
    private Player player;
    private Game game;

    private JFrame resumeGameFrame;
    JButton resumeGameBtn, newGameBtn, playBtn;
    private JRadioButton datasetTest, datasetDemo, cryptogramLetter, cryptogramNumber;

    public GUIGame(Player player) {
        this.player = player;
        new GUIPlayer(player);

        this.resumeGame();
    }

    /**
     * If user has a saved game state, ask if they would like to resume from it
     */
    void resumeGame() {
        if (player.hasSavedGame()) {
            resumeGameFrame = new JFrame("Resume Saved Game?");
            Container contentPane = resumeGameFrame.getContentPane();

            resumeGameBtn = new JButton("Resume Saved Game");
            resumeGameBtn.addActionListener(this);

            newGameBtn = new JButton("Start New Game");
            newGameBtn.addActionListener(this);

            // Build Layout
            JPanel resumeGamePnl = new JPanel(new GridLayout(2, 3));
            resumeGamePnl.add(resumeGameBtn);
            resumeGamePnl.add(newGameBtn);

            contentPane.add(resumeGamePnl);

            resumeGameFrame.pack();
            resumeGameFrame.setLocation(200, 200);
            resumeGameFrame.setVisible(true);
        } else {
            this.newGame();
        }
    }

    void resumeFromSavedGame() {
        try {
            this.game = new Game(player);
            System.out.println("Game successfully loaded from file!");

        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not resume a game; We will now create a new game: " + e.getMessage() + "\n");
            this.newGame();
        }

        close(resumeGameFrame);
        game.running();
    }

    // @TODO letter of number cryptogram etc
    void newGame() {

        resumeGameFrame = new JFrame("Play New Game");
        Container contentPane = resumeGameFrame.getContentPane();


        // DATASET
        JLabel datasetLbl = new JLabel("Choose Dataset: ");

        datasetTest = new JRadioButton("Test");
        datasetDemo = new JRadioButton("Demo");

        ButtonGroup dataset = new ButtonGroup();
        dataset.add(datasetTest);
        dataset.add(datasetDemo);


        // CRYPTOGRAM TYPE
        JLabel cryprogramTypeLbl = new JLabel("Cryptogram Type: ");

        cryptogramLetter = new JRadioButton("Letter");
        cryptogramNumber = new JRadioButton("Number");

        ButtonGroup cryptogramType = new ButtonGroup();
        cryptogramType.add(cryptogramLetter);
        cryptogramType.add(cryptogramNumber);


        // PLAY BUTTON
        playBtn = new JButton("Play");
        playBtn.addActionListener(this);

        // Build Layout
        JPanel newGamePnl = new JPanel(new GridLayout(3, 3));
        newGamePnl.add(datasetLbl);
        newGamePnl.add(datasetTest);
        newGamePnl.add(datasetDemo);

        newGamePnl.add(cryprogramTypeLbl);
        newGamePnl.add(cryptogramLetter);
        newGamePnl.add(cryptogramNumber);

        newGamePnl.add(new JLabel());
        newGamePnl.add(playBtn);

        contentPane.add(newGamePnl);

        resumeGameFrame.pack();
        resumeGameFrame.setLocation(200, 200);
        resumeGameFrame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent event) {

        if (event.getSource() == resumeGameBtn) {
            this.resumeFromSavedGame();
        }

        if (event.getSource() == newGameBtn) {
            close(resumeGameFrame);
            this.newGame();
        }

        if (event.getSource() == playBtn) {
            String dataset = "";
            String cryptogramType = "";

            if (datasetTest.isSelected()) {
                dataset = "games/test.txt";

            } else if (datasetDemo.isSelected()) {
                dataset = "games/cryptograms.txt";
            }

            if (cryptogramLetter.isSelected()) {
                cryptogramType = "letter";
            } else if (cryptogramNumber.isSelected()) {
                cryptogramType = "number";
            }

            if (!dataset.equals("") && !cryptogramType.equals("")) {
                close(resumeGameFrame);

                this.game = new Game(this.player, cryptogramType, dataset);
                game.running();
            }
        }

    }
}
