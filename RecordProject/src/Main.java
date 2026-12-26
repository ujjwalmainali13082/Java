public class Main {

    public static void main(String[] args) {

         for (int i = 1 ; i<=5 ; i ++){
             LPAStudent s = new LPAStudent("S90098" + i ,
                     switch (i) {
                 case 1 -> "Marry" ;
                 case 2 -> "Puyol" ;
                 case 3 -> "Ramos" ;
                 case 4 -> "akanji" ;
                 case 5 -> "Alaba" ;
                         default -> "Anonymous";},
                     "2000/01/01" , "Java Masterclass" );
             System.out.println(s);
         }
         Student pojoStudent = new Student("S90099" ,  "Ujjwal" , "2000/01/01" , "Java Masterclass");
         LPAStudent recordStudent = new LPAStudent("S90097" , "Shasank" , "2001/01/01" , "Java Masterclass") ;

        System.out.println(pojoStudent);
        System.out.println(recordStudent);

        pojoStudent.setClassList(pojoStudent.getClassList() + ", Java ocd Exam 825.");
        // LPAStudent.setClassList(LPAStudent.getClassList() + " Java ocd Exam 825");
        // record are built ot immutable //
        // record are built only to read record amd pass data they cannot be changed


        System.out.println(pojoStudent.getName() + " is taking " + pojoStudent.getClassList());
        System.out.println(recordStudent.name() + " is taking " + recordStudent.classList());


    }
}
