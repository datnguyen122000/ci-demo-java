package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void congHaiSoDuong() {
        assertEquals(6, new Calculator().sum(2, 3));
    }

    @Test
    void congSoAmVoiSoDuong() {
        assertEquals(0, new Calculator().sum(-1, 1));
    }
}