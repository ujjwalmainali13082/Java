public class Player {

    public String fullName;
    public int health;
    public String weapon;

    public void looseHealth(int damage){
        health = health - damage ;
        if (health < 0){
            System.out.println("Player is knocked out");
        }
    }

    public int healthRemaining(){
        return health;
    }

    public void restoreHealth(int extraHealth){
        health = health + extraHealth ;
        if (health > 100){
            System.out.println("Player's health is 100%");
            health = 100;
        }
    }
}
