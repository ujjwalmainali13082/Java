public class Main {

    public static void main(String[] args) {
        ComputerCase theCase = new ComputerCase("2208" , "Dell" , "240V");
        Motherboard theMotherboard = new Motherboard("BJ 220" , "Asus" ,
                4 , 6 , "v2.44");
        Monitor theMonitor = new Monitor("35inch Beast" , "Acer" ,
                35 , "2550 x 1440");
        PersonalComputer thePC = new PersonalComputer("2208" , "Dell"
                , theMonitor ,theCase , theMotherboard);

//        thePC.getMonitor().drawPixelAt(10,20,"red");
//        thePC.getComputerCase().pressPowerButton();
//        thePC.getMotherboard().loadProgram("Windows 11");
//
// instead of writting all the getters using pc's method and calling is good practice of composition
        //if we have to add software by creating other class then it will also inherit width height from parent class which is not needed in software
        // this shows that composition is better than inheritance

        thePC.powerUp();
    }
}
