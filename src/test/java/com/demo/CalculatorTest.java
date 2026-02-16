package com.demo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test(priority = 1)
    public void testAddition() {
        Assert.assertEquals(calc.add(10, 5), 15);
    }

    @Test(priority = 3)
    public void testSubtraction() {
        Assert.assertEquals(calc.subtract(10, 3), 7);
    }

    @Test(priority = 2)
    public void testDivision() {
        Assert.assertEquals(calc.divide(10, 2), 5);
    }

    @Test(priority = 4)
    public void testDivideByZero() {
        Assert.assertEquals(calc.divide(10, 0), -1);
    }
}
