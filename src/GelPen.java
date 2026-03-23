package src;
public class GelPen extends Pen {

    public GelPen(String color, Start start, Refill refill) {
        super(color, start, refill);
    }

    public void write() {
        checkIfOpen();

        System.out.println("GelPen smooth writing...");
        refill.write();
    }
}