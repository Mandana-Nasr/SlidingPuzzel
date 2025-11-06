public class Logik {
    private int[] tileNumbers;
    private int emptyIndex = 15;

    public Logik(int[] tileNumbers) {
        this.tileNumbers = tileNumbers;
    }

    public boolean slidingMetod(int index) {

        int tileValue;
        boolean rightOrdning=true;

        if (index == emptyIndex - 4) {
            System.out.println("ligger ovanpå");
            tileValue=tileNumbers[index];
            tileNumbers[index]=0;
            tileNumbers[emptyIndex]=tileValue;
            emptyIndex=index;

        }else if (index == emptyIndex +4) {
            System.out.println("ligger nedanför");
            tileValue=tileNumbers[index];
            tileNumbers[index]=0;
            tileNumbers[emptyIndex]=tileValue;
            emptyIndex=index;

        }else if (index == emptyIndex +1 && emptyIndex%4 !=3) {
            System.out.println("ligger höger");
            tileValue=tileNumbers[index];
            tileNumbers[index]=0;
            tileNumbers[emptyIndex]=tileValue;
            emptyIndex=index;

        }else if (index == emptyIndex -1 && emptyIndex%4 != 0) {
            System.out.println("vänster");
            tileValue=tileNumbers[index];
            tileNumbers[index]=0;
            tileNumbers[emptyIndex]=tileValue;
            emptyIndex=index;
        }

        for (int i = 0; i < 15 ; i++) {
            if (tileNumbers[i]!=i+1) {
                rightOrdning = false;
                break;
            }
        }
        if(tileNumbers[15]!=0){
           rightOrdning= false;
        }

return rightOrdning;
}

public void resetEmptyIndex() {
    emptyIndex=15;
}

}
