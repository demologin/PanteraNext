package com.javarush.lesson03.calc;

public class CalculatorService {

     double sum(double left, double right) {
        return left + right;
    }

     double subtract(double left, double right) {
        return left - right;
    }

     double multiply(double left, double right) {
        return left * right;
    }

     double divide(double left, double right) {
         if (Double.isNaN(right) || right==0) {
             throw new ArithmeticException("Divide by zero");
         }
        return left / right;
    }

}
