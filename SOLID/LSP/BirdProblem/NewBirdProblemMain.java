// Before: Penguin extends Bird but can't fly
// class Bird {
//     public void eat() {
//         System.out.println(getClass().getSimpleName() + " is eating");
//     }

//     public void fly() {
//         System.out.println(getClass().getSimpleName() + " is flying");
//     }
// }

// class Sparrow extends Bird {}

// class Penguin extends Bird {
//     @Override
//     public void fly() {
//         throw new UnsupportedOperationException("Penguins can't fly!");
//     }
// }

// public class NewBirdProblemMain {
//     public static void makeBirdFly(Bird bird) {
//         bird.fly(); // Crashes for Penguin!
//     }

//     public static void main(String[] args) {
//         makeBirdFly(new Sparrow()); // Works fine
//         makeBirdFly(new Penguin()); // UnsupportedOperationException!
//     }
// }

// TODO: Split Bird into a Bird interface (eat) and a FlyingBird interface (fly).
// TODO: Sparrow implements FlyingBird, Penguin implements only Bird.

class Bird {
    public void eat() {
        System.out.println(getClass().getSimpleName() + " is eating");
    }
}

class FlyingBird extends Bird {
    public void fly() {
        System.out.println(getClass().getSimpleName() + " is flying");
    }
}

class Sparrow extends FlyingBird {}

class Penguin extends Bird {}

public class NewBirdProblemMain {

    public static void makeBirdFly(FlyingBird bird) {
        bird.fly();
    }

    public static void main(String[] args) {

        makeBirdFly(new Sparrow());  // Works

        Bird penguin = new Penguin();
        penguin.eat();               // Works
    }
}