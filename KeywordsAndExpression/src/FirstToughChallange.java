public class FirstToughChallange {
    public static void main(String[] args) {
        int highScorePosition = calculateHighScorePosition(450);
        displayHighScorePosition("tim",highScorePosition );
    }
    public static void displayHighScorePosition(String playersName, int highScorePosition) {
        System.out.println(playersName + " managed to get into position "+highScorePosition +" on high score list");

    }

    public static int calculateHighScorePosition(int playerScore) {
        if (playerScore>=1000){
            return 1;}
        else if (playerScore>=500 && playerScore <1000 ) {
            return 2;
        } else if (playerScore>=100 && playerScore<500) {
            return 3;
        }
        else {
            return 4;
        }

    }
}
