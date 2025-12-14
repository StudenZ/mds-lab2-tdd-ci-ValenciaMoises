package com.mycompany.stringcalculator_valencia;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorTest {

    public StringCalculatorTest() {
    }

    // Iteración 1: Cadena vacía devuelve 0
    @Test
    public void testAddEmptyString() {
        System.out.println("Prueba: Cadena vacia");
        String numbers = "";
        int expResult = 0;
        
        // Aquí llamamos a tu archivo StringCalculator.java
        int result = StringCalculator.add(numbers); 
        
        assertEquals(expResult, result);
    }
}