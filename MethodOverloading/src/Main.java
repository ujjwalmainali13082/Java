public class Main {
      public static void main(String[] args) {

          System.out.println("New score is " +calculateScore("tim",500));
          System.out.println("New score is " +calculateScore(10));
    }
    public static int calculateScore(String playersName, int playerScore){
        System.out.println("player " + playersName +" scored "+playerScore+ " points");
        return playerScore*1000;
    }

    public static int calculateScore( int playerScore){
        System.out.println("unplayer  scored "+playerScore+ " points");
        return playerScore*1000;
    }
    public static int calculateScore( ){
        System.out.println("unknownplayer  scored nothing");
        return 0;

}}
