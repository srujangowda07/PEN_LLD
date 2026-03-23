package src;
public class BallPen extends Pen {

    public BallPen(String color, Start start, Refill refill) {
        super(color, start, refill);
    }

    public void write() {
        checkIfOpen();  
        System.out.println("BallPen writing...");
        refill.write();

        if (hasGrip) {
            System.out.println("Grip makes it smoother");
        }
    }
}