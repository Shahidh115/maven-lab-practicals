package com.university.lab08;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class executed by maven-surefire-plugin.
 */
class MainTest {

    @Test
    void testSquare() {
        Main app = new Main();
        assertEquals(64, app.square(8));
        assertEquals(0, app.square(0));
        assertEquals(25, app.square(-5));
    }
}
