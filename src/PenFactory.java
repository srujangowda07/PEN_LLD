package src;
public class PenFactory {

    public static Pen getPen(String type, String color, String startType) {

        Start start;

        if (startType.equalsIgnoreCase("click")) {
            start = new Click();
        } else if (startType.equalsIgnoreCase("cap")) {
            start = new Cap();
        } else {
            throw new RuntimeException("Invalid start type");
        }

        if (type.equalsIgnoreCase("ball")) {
            return new BallPen(color, start, new BallRefill());
        }

        if (type.equalsIgnoreCase("gel")) {
            return new GelPen(color, start, new GelRefill());
        }

        if (type.equalsIgnoreCase("ink")) {
            return new InkPen(color, start, new InkRefill());
        }

        throw new RuntimeException("Invalid pen type");
    }
}