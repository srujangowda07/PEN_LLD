package src;
public class InkRefill implements Refill {

    int ink = 120;

    public void write() {
        if (ink > 0) {
            System.out.println("Ink flowing...");
            ink -= 15;
        } else {
            System.out.println("No ink left!");
        }
    }

    public int getInk() {
        return ink;
    }
}