
package testing;

public class Triangle {

    private int sideA;
    private int sideB;
    private int sideC;

    // Default constructor
    public Triangle() {
        this.sideA = 1;
        this.sideB = 1;
        this.sideC = 1;
    }

    // Constructor with one side
    public Triangle(int length) {
        this.sideA = Math.abs(length);
        this.sideB = Math.abs(length);
        this.sideC = Math.abs(length);
    }

    // Constructor with three sides
    public Triangle(int a, int b, int c) {
        this.sideA = Math.abs(a);
        this.sideB = Math.abs(b);
        this.sideC = Math.abs(c);
    }

    // Getters
    public int getSideA() {
        return sideA;
    }

    public int getSideB() {
        return sideB;
    }

    public int getSideC() {
        return sideC;
    }

    // Set all three sides
    public void setSides(int a, int b, int c) {
        sideA = Math.abs(a);
        sideB = Math.abs(b);
        sideC = Math.abs(c);
    }

    // Set two equal sides
    public void setSides(int length, int other) {
        sideA = Math.abs(length);
        sideB = Math.abs(length);
        sideC = Math.abs(other);
    }

    // Set all sides equally
    public void setSides(int length) {
        sideA = Math.abs(length);
        sideB = Math.abs(length);
        sideC = Math.abs(length);
    }

    // Check equilateral triangle
    public boolean isEquilateral() {
        return sideA == sideB && sideB == sideC;
    }

    // Check isosceles triangle
    public boolean isIsosceles() {
        return !isEquilateral() &&
                (sideA == sideB ||
                        sideB == sideC ||
                        sideA == sideC);
    }

    // Check scalene triangle
    public boolean isScalene() {
        return sideA != sideB &&
                sideB != sideC &&
                sideA != sideC;
    }

    // Get triangle type
    public String getType() {
        if (isEquilateral()) {
            return "Equilateral";
        } else if (isIsosceles()) {
            return "Isosceles";
        } else {
            return "Scalene";
        }
    }

    // Calculate perimeter
    public int getPerimeter() {
        return sideA + sideB + sideC;
    }

    // Calculate average side length
    public double getAverageLength() {
        return (sideA + sideB + sideC) / 3.0;
    }

    // Create a copy
    public Triangle copy() {
        return new Triangle(sideA, sideB, sideC);
    }
}
