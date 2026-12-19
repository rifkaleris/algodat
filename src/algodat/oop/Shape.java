package algodat.oop;

/** OOP basics: an abstract base class with a template method ({@link #describe()}). */
public abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    public abstract double perimeter();

    public String describe() {
        return String.format("%s: area=%.2f, perimeter=%.2f", name, area(), perimeter());
    }
}
