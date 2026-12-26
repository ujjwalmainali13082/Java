public class WhileLoopChallange {
    public static void main(String[] args) {

        int number=4;
        int finishednumber=20;
        int e=0;
        int o=0;

        while (number<=finishednumber){
            number++;
            if (!isEvenNumber(number)){
                o+=1;
                continue;
            }
            System.out.println("Even Numbers are "+number);
            e+=1;
            if (e>=5){
                break;
            }
        }
        System.out.println("Total number of even are"+ e);
        System.out.println("Total number of odd are"+ o);
    }
        public static boolean isEvenNumber(int number){

            if (number%2==0){
                return true;
            }
                else {
                    return false;
            }
        }

    }

