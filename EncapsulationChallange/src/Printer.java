public class Printer {

    private int tonerLevel;
    private int pagesPrint;
    private boolean duplex;

    public int addToner(int tonerAmount){

        int tempAmount = tonerAmount + tonerLevel;
        if (tempAmount >100 || tempAmount < 0 ) {
            return -1;
        }
        tonerLevel+=tonerAmount ;
        return tonerLevel;
    }
    public int printPages(int pages) {
        
    }

    public Printer(int tonerLevel, int pagesPrint, boolean duplex) {
        this.tonerLevel = (tonerLevel >=0 && tonerLevel<=100) ? tonerLevel : -1 ;
        this.pagesPrint = pagesPrint;
        this.duplex = duplex;
    }
}
