package aspects;

public class IDGenerator {

    private int counter = 1;
    public void increment(){
        counter++;
    }

    public int getCounter() {
        return counter;
    }
}
