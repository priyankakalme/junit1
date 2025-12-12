package org.tcs.ioc;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class ComputeTest {
    static Compute compute;
@BeforeAll
 public static void before(){
     compute=new Compute();

}
@AfterAll
public static void after(){
    compute=null;
}
@BeforeEach
void beforeEach(){
    System.out.println("before each test");
}
    @AfterEach
    void afterEach(){
        System.out.println("after each test");
    }

    @Test
    void testAdd() {

        double a=10;
        double b=20;
        double expected=30;
        double actual=compute.add(a,b);
        assertEquals(expected,actual);
    }
    @Test
    void testAddTwozeros() {

        Compute compute=new Compute();
        double a=0;
        double b=0;
        double expected=0;
        double actual=compute.add(a,b);
        assertEquals(expected,actual);
    }
}