
package testing;

public class Triangle {

    private int sideA;
    private int sideB;
    private int sideC;

    // Default constructor
    public Triangle() {
        this(1);
    }

    // Single-side constructor
    public Triangle(int side) {
        setSides(side);
    }

    // Three-side constructor
    public Triangle(int sideA, int sideB, int sideC) {
        setSides(sideA, sideB, sideC);
    }

    // Set all three sides individually
    public void setSides(int sideA, int sideB, int sideC) {
        this.sideA = Math.abs(sideA);
        this.sideB = Math.abs(sideB);
        this.sideC = Math.abs(sideC);
    }

    // Set side A and B to length, and side C to other
    public void setSides(int length, int other) {
        this.sideA = Math.abs(length);
        this.sideB = Math.abs(length);
        this.sideC = Math.abs(other);
    }

    // Set all three sides to the same value
    public void setSides(int side) {
        this.sideA = Math.abs(side);
        this.sideB = Math.abs(side);
        this.sideC = Math.abs(side);
    }

    // Check equilateral triangle
    public boolean isEquilateral() {
        return sideA == sideB && sideB == sideC;
    }

    // Check isosceles triangle
    public boolean isIsosceles() {
        return (sideA == sideB ||
                sideB == sideC ||
                sideA == sideC) &&
                !isEquilateral();
    }

    // Check scalene triangle
    public boolean isScalene() {
        return sideA != sideB &&
                sideB != sideC &&
                sideA != sideC;
    }

    // Create a copy of triangle
    public Triangle copy() {
        return new Triangle(sideA, sideB, sideC);
    }

    // Calculate perimeter
    public int getPerimeter() {
        return sideA + sideB + sideC;
    }

    // Calculate average length
    public int getAverageLength() {
        return (sideA + sideB + sideC) / 3;
    }

    // Get side A
    public int getSideA() {
        return sideA;
    }

    // Get side B
    public int getSideB() {
        return sideB;
    }

    // Get side C
    public int getSideC() {
        return sideC;
    }
}
