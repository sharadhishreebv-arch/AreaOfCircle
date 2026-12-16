
package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AreaOfCircleTest {

    @Test
    public void testCalculateArea() {

        AreaOfCircle circle = new AreaOfCircle();

        double result = circle.calculateArea(5);

        assertEquals(78.5398, result, 0.001);
    }

    @Test
    public void testZeroRadius() {

        AreaOfCircle circle = new AreaOfCircle();

        double result = circle.calculateArea(0);

        assertEquals(0.0, result);
    }
}
