public class Main {
    public static void main(String[] args) {

//        Player player = new Player();
//        player.name="Tim"; // problem 2 as (we change name all the fields of the name becomes invalid
//        // for small programs its is ok but when dealing with huge program it is v.difficult)
//        player.health=80;
//        player.weapon="M416";
//
//        int damage = 30;
//        player.looseHealth(damage);
//        System.out.println("Remaining health is " + player.healthRemaining());
//        player.health = 200;     // problem one allowing direct access to obj causes problem (it bypassed the operation )
//        player.looseHealth(22);
//        System.out.println("Remaining health is " + player.healthRemaining());

        EnhancedPlayer  tim = new EnhancedPlayer("tim" , 2000 , "Sword");
        System.out.println("Initial health is " + tim.healthRemaining());
  }
}
