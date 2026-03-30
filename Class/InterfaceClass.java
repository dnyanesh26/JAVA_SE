package Class;

public class InterfaceClass {

}

interface Vehicle {
    // 1. Variable (Constant)
    int MAX_SPEED = 120;

    // 2. Abstract Method (The 'What')
    void move();

    // 3. Default Method (The 'How' - provided by default)
    default void stop() {
        applyBrakes();
        System.out.println("Vehicle has stopped.");
    }

    // 4. Static Method (Utility)
    static boolean isSpeedValid(int speed) {
        return speed <= MAX_SPEED;
    }

    // 5. Private Method (Internal Logic)
    private void applyBrakes() {
        System.out.println("Applying internal braking logic...");
    }
}

class Car implements Vehicle {
    @Override
    public void move() {
        System.out.println("The car is driving on four wheels.");
    }
}