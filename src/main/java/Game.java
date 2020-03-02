import java.util.ArrayList;

public class Game {

    Player currentPlayer;
    String playerGameMapping;
    ArrayList<Character> inputs = new ArrayList();


    public Game(Player p, String cryptType){

        try {
            Cryptogram crypto = generateCryptogram(cryptType);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

    }


    public Game(Player p){
        try {
            Cryptogram crypto = generateCryptogram("letter");
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }


    public String getHint(){
        return "";
    }


    public void loadPlayer(){

    }


    public void playGame(){

    }


    public Cryptogram generateCryptogram(String cryptType) throws IllegalAccessException{
        if(cryptType.equals("letter")){
            return new LetterCryptogram();

        } else if(cryptType.equals("number")){
            return new NumberCryptogram();

        } else{
            throw new IllegalAccessException("Please enter a valid type: 'letter' or 'number'");
        }
    }


    public void enterLetter(Character input){
        inputs.add(input);
    }


    public void undoLetter(){
        int inputsSize = inputs.size();
        inputs.remove(inputsSize-1);
    }


    public void viewFrequencies(){

    }


    public void saveGame(){
        // write to file
    }


    public Game loadGame(){
        // load from file

        Game a = new Game(currentPlayer);
        return a;
    }


    public void showSolution(){

    }

}
