package src;
public class BallRefill implements Refill {

    int ink = 100;

    public void write() {
        if (ink > 0) {
            System.out.println("Ball refill writing...");
            ink -= 10;
        } else {
            System.out.println("No ink left!");
        }
    }

    public int getInk() {
        return ink;
    }
}