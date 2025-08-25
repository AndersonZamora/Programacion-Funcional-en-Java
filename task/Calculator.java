package com.cincout.proyecto.task;

import com.cincout.proyecto.interfaces.IOperation;

public class Calculator {
    public void operateAndPrint(int a, int b, IOperation op) {
        int result = op.operation(a, b);

        System.out.println("Resultado: " + result);
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        calculator.operateAndPrint(5, 9, (a, b) -> a + b);
        calculator.operateAndPrint(5, 7, (a, b) -> a - b);
        calculator.operateAndPrint(5, 2, (a, b) -> a * b);
        calculator.operateAndPrint(5, 10, (a, b) -> a / b);
    }
}
