package src;
public class Main {

    public static void main(String[] args) {

        // Test 1: Ball pen with click
        System.out.println("Test 1");
        Pen p1 = PenFactory.getPen("ball", "blue", "click");
        p1.open();
        p1.write();
        p1.close();

        // Test 2: Gel pen with cap
        System.out.println("\nTest 2");
        Pen p2 = PenFactory.getPen("gel", "black", "cap");
        p2.open();
        p2.write();
        p2.close();

        // Test 3: Ink pen without opening
        System.out.println("\nTest 3");
        try {
            Pen p3 = PenFactory.getPen("ink", "red", "cap");
            p3.write();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Test 4: Grip effect
        System.out.println("\nTest 4");
        Pen p4 = PenFactory.getPen("ball", "green", "click");
        p4.open();
        p4.addGrip();
        p4.write();
        p4.close();

        // Test 5: Invalid type
        System.out.println("\nTest 5");
        try {
            Pen p5 = PenFactory.getPen("marker", "blue", "click");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}