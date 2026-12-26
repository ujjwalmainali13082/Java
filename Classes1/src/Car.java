public class Car {
    private String Company = "Hero" ;
    private String Model = "Xpulse" ;
    private String Color = " Red" ;
    private int CC = 200 ;
    private boolean FIEngine = true ;

    public String getCompany(){
        return Company ;
    }

    public String getModel() {
        return Model;
    }

    public String getColor() {
        return Color;
    }

    public int getCC() {
        return CC;
    }

    public boolean isFIEngine() {
        return FIEngine;
    }

    public void setCompany(String Company){
        if (Company == null) { Company= "Unknown"; }
        String LowerCase = Company.toLowerCase();
        switch (LowerCase){
            case "holden" , "Hero" , "Yamaha" -> this.Company = Company ;
            default -> this.Company = "Unsupported" ;
        }

    }

    public void setModel(String model) {
        Model = model;
    }

    public void setColor(String color) {
        Color = color;
    }

    public void setCC(int CC) {
        this.CC = CC;
    }

    public void setFIEngine(boolean FIEngine) {
        this.FIEngine = FIEngine;
    }

    public void describeCar() {
         System.out.println(Company + " " +
                 Model + " " +
                 CC + " " +
                 Color + " " +
                 (FIEngine ?  " FIEngine " : ""));
     }
}
