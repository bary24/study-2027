public class Lasagna {
    int lasagnaLayers;;

    public   Lasagna(int x){
        this.lasagnaLayers=x;

    }

    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }

    // TODO: define the 'remainingMinutesInOven()' method
        public int remainingMinutesInOven(int timeInOven){
            return expectedMinutesInOven()-timeInOven;
        }

    // TODO: define the 'preparationTimeInMinutes()' method
        public int preparationTimeInMinutes(int numberOfLayers){
            int timeForOneLayer=2;
            return numberOfLayers*timeForOneLayer;
        }

    // TODO: define the 'totalTimeInMinutes()' method
        public int totalTimeInMinutes(int numberOfLayers,int timeInOven){
            return (numberOfLayers*2)+timeInOven;
        }

        public void printLasagnaLayers(){
            System.out.println("Number of layers in lasagna: " + lasagnaLayers);
        }

        public static void  main (String[] args){
            Lasagna lasagna=new Lasagna(3);
         
            int remainingMinutesinOven=lasagna.remainingMinutesInOven(30);
            System.out.println("Remaining minutes in oven: " + remainingMinutesinOven);
        }
}




