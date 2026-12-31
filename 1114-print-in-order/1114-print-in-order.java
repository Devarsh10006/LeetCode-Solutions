
import java.util.concurrent.Semaphore;

class Foo {

    // Declare Semaphores as instance variables
    // So all three methods can access them

    Semaphore first;
    Semaphore second;
    Semaphore third;

    // Constructor
    public Foo() {

        // Initially first thread gets permission to execute
        first = new Semaphore(1);

        // Second thread must wait
        second = new Semaphore(0);

        // Third thread must wait
        third = new Semaphore(0);
    }

    // First method
    public void first(Runnable printFirst) throws InterruptedException {

        // Acquire permission
        // Since first has 1 permit, it executes immediately
        first.acquire();

        // Print "first"
        printFirst.run();

        // Give permission to second method
        second.release();
    }

    // Second method
    public void second(Runnable printSecond) throws InterruptedException {

        // Wait until first method releases a permit
        second.acquire();

        // Print "second"
        printSecond.run();

        // Give permission to third method
        third.release();
    }

    // Third method
    public void third(Runnable printThird) throws InterruptedException {

        // Wait until second method releases a permit
        third.acquire();

        // Print "third"
        printThird.run();
    }
}