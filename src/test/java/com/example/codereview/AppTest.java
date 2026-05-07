package com.example.codereview;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit test class.
 */
public class AppTest {

    /**
     * Test add method.
     */
    @Test
    public void testAdd() {
        final App app = new App();
        assertEquals(5, app.add(2, 3));
    }
}