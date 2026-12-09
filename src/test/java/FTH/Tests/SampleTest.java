package FTH.Tests;

import org.testng.annotations.Test;

public class SampleTest {

    @Test
    public void testOne() throws InterruptedException {

        System.out.println("Test One Started: "
                + Thread.currentThread().getName());

        Thread.sleep(5000);

        System.out.println("Test One Completed");
    }

    @Test
    public void testTwo() throws InterruptedException {

        System.out.println("Test Two Started: "
                + Thread.currentThread().getName());

        Thread.sleep(5000);

        System.out.println("Test Two Completed");
    }
}