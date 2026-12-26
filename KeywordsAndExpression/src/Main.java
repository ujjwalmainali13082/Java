public class Main {
    public static void main(String[] args) {
 boolean gameOver=true;
 int score=500;
 int levelCompleted=5;
 int bonus=100;
calculateScore(gameOver,score,levelCompleted,bonus);
gameOver=true;
score=1000;
levelCompleted=10;
bonus=200;
    }

    public static void calculateScore(boolean gameOver, int score, int levelCompleted, int bonus) {
int finalScore=score;
if (gameOver== true){
    finalScore+=(levelCompleted*bonus);
    System.out.println("your final score was" +finalScore);
}

    }
}
