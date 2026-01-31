package ru.netology.services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VacationCalculatorTest {

    @Test
    void testFirstExample() {
        VacationCalculator service = new VacationCalculator();
        int expected = 3;
        int actual = service.calculate(10000, 3000, 20000);
        assertEquals(expected, actual);
    }

    @Test
    void testSecondExample() {
        VacationCalculator service = new VacationCalculator();
        int expected = 2;
        int actual = service.calculate(100000, 60000, 150000);
        assertEquals(expected, actual);
    }
}