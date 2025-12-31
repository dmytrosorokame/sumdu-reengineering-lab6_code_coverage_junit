package sample;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static java.time.Duration.ofSeconds;

class UtilsJUnit5Test {

    @BeforeAll
    public static void setUpClass() throws Exception {
        System.out.println("* UtilsJUnit5Test: @BeforeAll method");
    }

    @AfterAll
    public static void tearDownClass() throws Exception {
        System.out.println("* UtilsJUnit5Test: @AfterAll method");
    }

    @BeforeEach
    public void setUp() {
        System.out.println("* UtilsJUnit5Test: @BeforeEach method");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("* UtilsJUnit5Test: @AfterEach method");
    }

    @Test
    void helloWorldCheck() {
        System.out.println("* UtilsJUnit5Test: test method 1 - helloWorldCheck()");
        assertEquals("Hello, world!",
                Utils.concatWords("Hello", ", ", "world", "!"),
                "* Test method 1 is failed");
    }

    @Test
    void testWithTimeout() {
        System.out.println("* UtilsJUnit5Test: test method 2 - testWithTimeout()");
        assertTimeout(
                ofSeconds(1),
                () -> {
                    final int factorialOf = 1 + (int) (1000 * Math.random());
                    System.out.println("computing " + factorialOf + '!');
                    String result = Utils.computeFactorial(factorialOf);
                    System.out.println("digits: " + result.length());
                    assertNotNull(result);
                },
                "* Test method 2 is failed"
        );
    }

    @Test
    public void checkExpectedException() {
        System.out.println("* UtilsJUnit5Test: test method 3 - checkExpectedException()");
        assertThrows(
                IllegalArgumentException.class,
                () -> {
                    final int factorialOf = -5;
                    System.out.println(factorialOf + "! = " +
                            Utils.computeFactorial(factorialOf));
                },
                "* Test method 3 is failed"
        );
    }

    @Disabled("Do not run")
    @Test
    public void temporarilyDisabledTest() throws Exception {
        System.out.println("* UtilsJUnit5Test: test method 4 - temporarilyDisabledTest()");
        assertEquals("Malm\u00f6", Utils.normalizeWord("Malmo\u0308"));
    }
}

