import java.util.ArrayList;

    public class Game {

        Player currentPlayer;
        String playerGameMapping;
        ArrayList<Character> inputs = new ArrayList();


        public static void main(String args[]) {

            if (args[0].equals("letter")) {
                Game g = new Game("letter");
            } else if(args[0].equals("number")) {
                Game g = new Game("number");
            }

        }




        public Game(String cryptType){                                  // public Game(String cryptType){

            String cypheredAlphabet;
            String answerAlphabet;

            try {
                Cryptogram crypto = generateCryptogram(cryptType);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }

            // 1) put character by character the cryptogram cypher alphabet into an ArrayList<char>
            // 2) same again with normal alphabet (answer)
            // 3) output the cyphered alphabet beneath an arraylist that looks like ---- ---- -----
            // 4) as the user enters a letter, add it from left to right a--- --a- --a-a
            // 5) ab-- -ba- b-a-a
            // 6) undo right to left a--- --a- --a-a


        }


//        public Game(Player p){
//            try {
//                Cryptogram crypto = generateCryptogram("letter");
//            } catch (IllegalAccessException e) {
//                e.printStackTrace();
//            }
//        }


        public String getHint(){
            return "";
        }


        public void loadPlayer(){

        }


        public void playGame(Game g){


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

            Game a = new Game("letter");
            return a;
        }


        public void showSolution(){

        }

    }

