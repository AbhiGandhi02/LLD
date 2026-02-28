// Before: Square extends Rectangle but breaks its contract
class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }
}

class Square extends Rectangle {
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width; // Forces equal sides
    }

    @Override
    public void setHeight(int height) {
        this.width = height; // Forces equal sides
        this.height = height;
    }
}

// Client code that breaks with Square
public class OldRectangleMain {
    public static void resize(Rectangle rect) {
        rect.setWidth(5);
        rect.setHeight(10);
        // Expects area = 50, but Square gives 100
        System.out.println("Area: " + rect.getArea());
    }

    public static void main(String[] args) {
        resize(new Rectangle()); // Area: 50
        resize(new Square());    // Area: 100 -- LSP violation!
    }
}

// TODO: Refactor using a Shape interface with getArea().
// TODO: Rectangle and Square should be independent implementations of Shape.