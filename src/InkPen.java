package src;
public class InkPen extends Pen {

    public InkPen(String color, Start start, Refill refill) {
        super(color, start, refill);
    }

    public void write() {
        checkIfOpen();

        System.out.println("InkPen writing...");
        refill.write();
    }
}