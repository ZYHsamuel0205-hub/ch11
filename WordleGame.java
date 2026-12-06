public class WordleGame {
    
    private int guessesLeft;
    private boolean solved;
    private String secret; 
    
    WordleGame(String secret) {
        guessesLeft = 6;
        solved = false;
        this.secret = secret;
    }
    
    public int getGuessesLeft() {
        return guessesLeft;
    }
    
    public boolean isSolved() {
        return solved;
    }
    
    public boolean isOver() {
        if (guessesLeft == 0 || solved) {
            return true;
        } else {
            return false;
        }
    }
    
    public String guess(String word) {
    
        String pattern = "";
            
        if (isOver()) {
            return "GAME OVER";
        }
        
        guessesLeft -= 1;
        
        if (word.equals(secret)) {
        solved = true;
        }
    
          for (int i = 0; i < 5; i++) {
             if (word.substring(i, i + 1).equals(secret.substring(i, i + 1))) {
                pattern += "G";
             } else if (secret.indexOf(word.substring(i, i + 1)) != -1) {
                pattern += "Y";
             } else {
                 pattern += "-";
             }
          }
     return pattern;
  }
}