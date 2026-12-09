public class WordleGame {

    //instance variables
    private int guesses;
    private String secret;
    private boolean isSolved;

    public WordleGame(String secret) {
        isSolved = false;
        this.secret = secret;

    }

    public int getGuessesLeft() {

        return 6- guesses;

    }

    public boolean isSolved() {
        return isSolved;
    }

    public boolean isOver() {
        if(guesses == 6 || isSolved) {
            return true;
        } 
        return false;

    }

  public String guess(String word) {
    if (isOver()) {
        return "GAME OVER";
    }

    String pattern = "";
    for (int i = 0; i < word.length(); i++) {
        String letter = word.substring(i, i + 1);

        if (letter.equals(secret.substring(i, i + 1))) {
            pattern += "G";                    
        } else if (secret.indexOf(letter) != -1) {
            pattern += "Y";                    
        } else {
            pattern += "-";                    
        }
    }

    
    guesses++;


    if (word.equals(secret)) {
        isSolved = true;
    }


    return pattern;
}

}
