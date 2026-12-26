public class Fish extends Animal{

     private int gills;
     private int fins;

    public Fish(String type,  double weight, int gills, int fins) {
        super(type, "Small", weight);
        this.gills = gills;
        this.fins = fins;
    }

    public void moveMuscle(){
        System.out.println("Muscle moving");
    }

    public void moveBackfin() {
        System.out.println("Backfin moving");
    }

    @Override
    public void move(String speed) {
        super.move(speed);
        moveMuscle();
        if (speed == "Fast" ){
            moveBackfin();
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "Fish{" +
                "gills=" + gills +
                ", fins=" + fins +
                '}';
    }
}
