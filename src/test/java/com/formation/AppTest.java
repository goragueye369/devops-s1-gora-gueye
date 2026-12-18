package com.formation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void addDoitRetournerLaSomme() {
        assertEquals(5, new App().add(2, 3));
    }
}
