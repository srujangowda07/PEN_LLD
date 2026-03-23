package src;
public class GelRefill implements Refill {

    int ink = 110;

    public void write() {
        if (ink > 0) {
            System.out.println("Gel ink smooth flow...");
            ink -= 12;
        } else {
            System.out.println("No ink left!");
        }
    }

    public int getInk() {
        return ink;
    }
}