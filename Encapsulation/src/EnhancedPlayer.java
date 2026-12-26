public class EnhancedPlayer {

    private String fullName;
    private int healthPercentage;
    private String weapons;

    public EnhancedPlayer(String fullName) {
        this(fullName, 100 , "M416");
        this.fullName = fullName;
    }

    public EnhancedPlayer(String fullName, int health, String weapons) {
        this.fullName = fullName;
        if (health <=0){
            this.healthPercentage = 1;
        } else if (health > 100) {
            this.healthPercentage = 100 ;
        } else  {
            this.healthPercentage = health ;
        }
        this.weapons = weapons;
    }
    public void looseHealth(int damage){
        healthPercentage = healthPercentage - damage ;
        if (healthPercentage < 0){
            System.out.println("Player is knocked out");
        }
    }

    public int healthRemaining(){
        return healthPercentage;
    }

    public void restoreHealth(int extraHealth){
        healthPercentage = healthPercentage + extraHealth ;
        if (healthPercentage > 100){
            System.out.println("Player's health is 100%");
            healthPercentage = 100;
        }
    }
}
