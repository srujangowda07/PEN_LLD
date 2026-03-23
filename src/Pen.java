package src;
public abstract class Pen {

    String color;
    Start start;
    Refill refill;
    boolean hasGrip = false;
    boolean isOpen = false;

    public Pen(String color, Start start, Refill refill) {
        this.color = color;
        this.start = start;
        this.refill = refill;
    }

    public void open() {
        start.open();
        isOpen = true;
    }

    public void close() {
        start.close();
        isOpen = false;
    }

    public void addGrip() {
        hasGrip = true;
    }

    protected void checkIfOpen() {
        if (!isOpen) {
            throw new RuntimeException("Pen is closed! Open it before writing.");
        }
    }

    public abstract void write();
}