import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

import static java.lang.Integer.min;

public class GUIGame extends GUI implements ActionListener {
    private Player player;
    private Game game;

    private final static Integer CHARACTERS_PER_LINE = 25;

    private JFrame resumeGameFrame, currentGameStateFrame, makeGuessFrame, gameWonFrame, hintHelp;
    JButton resumeGameBtn, newGameBtn, playBtn, undoBtn;
    private JRadioButton datasetTest, datasetDemo, cryptogramLetter, cryptogramNumber;

    public GUIGame(Player player) {
        this.player = player;
//        new GUIPlayer(player);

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

        } catch (FileNotFoundException e) {
            // @TODO Replace with GUI element
            System.out.println("Error: Could not resume a game; We will now create a new game: " + e.getMessage() + "\n");
            this.newGame();
        }

        close(resumeGameFrame);
        this.playing();
    }

    /**
     * Choose the dataset and cryptogram type to be played
     */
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


    void playing() {
        // Check if player has won
        if (game.hasWon()) {
            gameWonGUI();

        } else {
            currentGameStateGUI();
        }
    }

    private void currentGameStateGUI() {
        close(currentGameStateFrame); // Close frame if already open

        currentGameStateFrame = new JFrame("Cryptograms | Playing");
        Container contentPane = currentGameStateFrame.getContentPane();

        ArrayList<String> encipheredPhrase = game.getEncipheredPhrase();
        HashMap<String, Integer> frequencies = game.getCryptogram().getFrequencies();
        ArrayList<GameGuess> guesses = game.getGuesses();

        int cols = min(encipheredPhrase.size(), CHARACTERS_PER_LINE);
        int rows = encipheredPhrase.size() / cols;

        while (cols * rows < encipheredPhrase.size()) {
            rows ++;
        }

        JPanel playingPnl = new JPanel(new GridLayout(rows + 1, 1)); // +1 For action buttons at bottom

        for (int i = 0; i < rows; i++) { // For each row

            JPanel rowPnl = new JPanel(new GridLayout(4, 1));

            JPanel encipheredPnl = new JPanel(new GridLayout(1, cols));
            JPanel frequenciesPnl = new JPanel(new GridLayout(1, cols));
            JPanel guessesPnl = new JPanel(new GridLayout(1, cols));

            for (int j = 0; j < cols; j++) { // For each col in row
                int index = (i * cols) + j;

                if (index >= encipheredPhrase.size()) { // Avoid Out of bounds exception
                    encipheredPnl.add(new JLabel());
                    guessesPnl.add(new JLabel());
                    frequenciesPnl.add(new JLabel());
                    continue;
                }

                encipheredPnl.add(new JLabel(encipheredPhrase.get(index), SwingConstants.CENTER)); // Enciphered Chars

                GameGuess guess = guesses.get(index);
                if (guess.couldHaveBeenEnciphered()) {
                    JButton guessBtn = new JButton(guess.getGuess());
                    guessBtn.addActionListener(e -> this.makeGuessGUI(guess) );

                    guessesPnl.add(guessBtn);

                    // Record letter frequency
                    frequenciesPnl.add(new JLabel(String.valueOf(frequencies.get(guess.getEnciphered())), SwingConstants.CENTER));

                } else {
                    guessesPnl.add(new JLabel(guess.getGuess(), SwingConstants.CENTER));
                    frequenciesPnl.add(new JLabel());
                }
            }

            // Build Layout
            rowPnl.add(encipheredPnl);
            rowPnl.add(guessesPnl);
            if (game.showLetterFrequency()) {rowPnl.add(frequenciesPnl); }

            playingPnl.add(rowPnl);
        }


        // Help Buttons
        JPanel helpBtnsPnl = new JPanel(new GridLayout(1, 3));

        JButton undoBtn = new JButton("Undo Move");
        undoBtn.addActionListener(e -> {
            close(currentGameStateFrame);
            game.undo();
            currentGameStateGUI();
        });
        undoBtn.setEnabled(game.canUndo());
        helpBtnsPnl.add(undoBtn);

        JButton freqBtn = new JButton("Letter Frequency: " + game.showLetterFrequencyString());
        freqBtn.addActionListener(e -> {
            close(currentGameStateFrame);
            game.toggleShowLetterFrequency();
            currentGameStateGUI();
        });
        helpBtnsPnl.add(freqBtn);

        JButton saveGameBtn = new JButton("Save");
        saveGameBtn.addActionListener(e -> {
            close(currentGameStateFrame);
            game.saveGame();
            new GUILogin(); // Save Game
        });
        helpBtnsPnl.add(saveGameBtn);

        JButton quitGameBtn = new JButton("Quit");
        quitGameBtn.addActionListener(e -> {
            close(currentGameStateFrame);
            new GUILogin(); // Begin a new game
        });
        helpBtnsPnl.add(quitGameBtn);

        JButton hintBtn = new JButton("Hint");
        hintBtn.addActionListener(e -> {
            close(currentGameStateFrame);
            try {
                String z = game.getHint();
                if (z == null){
                    hintHelpGUI();                 // Cannot understand why this does not work.
                }
            } catch (CharacterNotFoundException ex) {
                ex.printStackTrace();
            }
            playing();
        });
        helpBtnsPnl.add(hintBtn);

        // Build Layout
        playingPnl.add(helpBtnsPnl);

        contentPane.add(playingPnl, BorderLayout.NORTH);

        currentGameStateFrame.pack();
        currentGameStateFrame.setLocation(200, 200);
        currentGameStateFrame.setVisible(true);
    }



    // Display an alphabet from which to make the guess
    private void makeGuessGUI(GameGuess guess) {
        close(makeGuessFrame);

        makeGuessFrame = new JFrame("Cryptograms | Make Guess");
        Container contentPane = makeGuessFrame.getContentPane();

        // Letters from alphabet
        String alphabet = Cryptogram.ALPHABET;
        JPanel alphabetPnl = new JPanel(new GridLayout(1, alphabet.length() / 9));

        for (Character letter : Cryptogram.getAlphabetAsArray()) {

            JButton letterBtn = new JButton(String.valueOf(letter));
            letterBtn.addActionListener(e -> {
                close(makeGuessFrame);
                game.enterLetter(guess.getEnciphered(), letter);
                playing();
            });

            // Check if this letter has already been used in a guess
            if (game.getPlayerGameMapping().containsValue(letter)) {
                letterBtn.setEnabled(false);
            }

            alphabetPnl.add(letterBtn);
        }

        // Build layout
        JPanel makeGuessPnl = new JPanel(new GridLayout(2, 1));
        makeGuessPnl.add(new JLabel("Guessing for: " + guess.getEnciphered()));
        makeGuessPnl.add(alphabetPnl);
        contentPane.add(makeGuessPnl, BorderLayout.NORTH);

        makeGuessFrame.pack();
        makeGuessFrame.setLocation(200, 400);
        makeGuessFrame.setVisible(true);
    }


    private void hintHelpGUI(){
        close(hintHelp);

        hintHelp = new JFrame("Remove a guess first!");
        Container contentPane = hintHelp.getContentPane();

        JButton closeGameBtn = new JButton("Close");
        closeGameBtn.addActionListener(e -> {
            close(hintHelp);
        });

        JPanel hintHelpPn1 = new JPanel(new GridLayout(2, 1));
        hintHelpPn1.add(new JLabel("Remove a guess to get a hint!"));
        hintHelpPn1.add(closeGameBtn);
        contentPane.add(hintHelpPn1, BorderLayout.NORTH);

        hintHelp.pack();
        hintHelp.setLocation(400, 600);
        hintHelp.setVisible(true);

    }

    private void gameWonGUI() {
        close(currentGameStateFrame);
        close(gameWonFrame); // Close frame if already open

        gameWonFrame = new JFrame("Cryptograms | Game Won!");
        Container contentPane = gameWonFrame.getContentPane();

        JButton closeGameBtn = new JButton("Close");
        closeGameBtn.addActionListener(e -> {
            close(gameWonFrame);
            new GUILogin(); // Begin a new game
        });

        // Build layout
        JPanel gameWonPnl = new JPanel(new GridLayout(2, 1));
        gameWonPnl.add(new JLabel("You Won!")); // @TODO Display game stats here
        gameWonPnl.add(closeGameBtn);
        contentPane.add(gameWonPnl, BorderLayout.NORTH);

        gameWonFrame.pack();
        gameWonFrame.setLocation(200, 400);
        gameWonFrame.setVisible(true);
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
                this.playing();
            }
        }

    }
}
