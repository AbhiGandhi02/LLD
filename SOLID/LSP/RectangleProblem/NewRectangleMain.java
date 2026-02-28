// Before: Square extends Rectangle but breaks its contract
class Rectangle implements Shape{
    int width;
    int height;

    public Rectangle(int width, int height){
        this.width = width;
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

class Square implements Shape {
    int size;

    public Square(int size){
        this.size = size;
    }

    public void setSide(int size) {
        this.size = size;
    }

    @Override
    public int getArea(){
        return size * size;
    }
}

interface Shape{
    int getArea();
}

// Client code that breaks with Square
public class NewRectangleMain {
    public static void printArea(Shape shape) {
        // Expects area = 50, but Square gives 100
        System.out.println("Area: " + shape.getArea());
    }

    public static void main(String[] args) {
       Shape rect = new Rectangle(5, 10);
        printArea(rect);

        Shape square = new Square(5);
        printArea(square); 
    }
}

// TODO: Refactor using a Shape interface with getArea().
// TODO: Rectangle and Square should be independent implementations of Shape.