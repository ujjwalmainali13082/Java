public class Main {
    public static void main(String[] args) {

        Animal animal = new Animal("Generic Animal","Huge" ,400);
        doAnimalStuffs(animal , "slow");

        Dog dog = new Dog();
        doAnimalStuffs(dog , "fast");

        Dog yerkie = new Dog("Yerkie" ,20 );
        doAnimalStuffs(yerkie , "fast");

        Dog German = new Dog("German Shephard" , 49);
        doAnimalStuffs(German , "fast");

        Fish goldie = new Fish("goldie" , 0.25 , 2 , 4);
        doAnimalStuffs(goldie,"fast");

        }

    public static void doAnimalStuffs(Animal animal , String speed) {
        animal.makeNoise();
        animal.move(speed);
        System.out.println(animal);
        System.out.println("_ _ _ _ _ _ _ _ _ _ _");
    }
}
