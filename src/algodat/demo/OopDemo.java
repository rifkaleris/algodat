package algodat.demo;

import algodat.oop.Circle;
import algodat.oop.Rectangle;
import algodat.oop.Shape;
import algodat.oop.Square;

/** Demonstrates the introductory OOP classes: abstraction, inheritance, polymorphism. */
public final class OopDemo {
    private OopDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== OOP DEMO ===");
        Shape[] shapes = {new Circle(1.5), new Rectangle(2, 3), new Square(4)};
        for (Shape s : shapes) {
            System.out.println("  " + s.describe());
        }
        try {
            new Circle(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("  invalid radius -> " + e.getMessage());
        }
    }
}
