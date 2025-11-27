package com.javarush.lesson03.calc;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private CalculatorService calculatorService;

    @BeforeAll
    static void init() {
        System.out.println("Before All");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("After All");
    }

    @BeforeEach
    void setUp() {
        calculatorService = new CalculatorService();
        System.out.println("calculatorService created");
    }

    @ParameterizedTest
    @CsvSource({
            "-2,-2,-4",
            "-20,20,0",
            "2,3,5",
            "21,21,42",
    })
    @DisplayName("When perform additional then results correct")
    void whenPerformAdditional_ThenResultsCorrect(int left, int right, double expected) {
        //when
        double actual = calculatorService.sum(left, right);
        //then
        double delta = 1e-10;
        assertEquals(expected, actual, delta, "Incorrect result additional");
    }

    @Test
    @DisplayName("When perform subtraction then result is correct")
    void whenPerformSubtractionThenResultIsCorrect() {
        double expected = 0.000000000001;
        double actual = calculatorService.subtract(2, 2);
        double delta = 1e-10;
        assertEquals(expected, actual, delta, "Incorrect result subtraction");
    }

    @ParameterizedTest
    @CsvSource({
            "-2,-2,4",
            "-20,20,-400",
            "2,3,6",
            "2,21,42",
    })
    @DisplayName("When perform mul then result is correct")
    void whenPerformMulThenResultIsCorrect(int left, int right, double expected) {
        double actual = calculatorService.multiply(left, right);
        double delta = 1e-10;
        assertEquals(expected, actual, delta, "Incorrect result multiplication");
    }


    @Test
    @DisplayName("When perform vivide then result is correct")
    void whenPerformVivideThenResultIsCorrect() {
        double expected = 1.000000000001;
        double actual = calculatorService.divide(2, 2);
        double delta = 1e-10;
        assertEquals(expected, actual, delta, "Incorrect result division");

    }


    @Test
    @DisplayName("When arg divide by zero Then throw AE")
    void whenArgDivideByZeroThenThrowAe() {
        assertThrows(ArithmeticException.class, () -> calculatorService.divide(2, 0));
        assertThrows(ArithmeticException.class, () -> calculatorService.divide(2, Double.NaN));
    }

    @AfterEach
    void tearDown() {
        calculatorService = null;
        System.out.println("Tear down");
    }
}