package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class FizzBuzzTest {

    @Test
    public void devuelveNumeroCuandoNoEsMultiploDe3Ni5() {
        assertEquals("1", FizzBuzz.of(1));
        assertEquals("2", FizzBuzz.of(2));
        assertEquals("4", FizzBuzz.of(4));
    }

    @Test
    public void devuelveFizzParaMultiplosDe3() {
        assertEquals("Fizz", FizzBuzz.of(3));
        assertEquals("Fizz", FizzBuzz.of(6));
        assertEquals("Fizz", FizzBuzz.of(9));
    }

    @Test
    public void devuelveBuzzParaMultiplosDe5() {
        assertEquals("Buzz", FizzBuzz.of(5));
        assertEquals("Buzz", FizzBuzz.of(10));
    }

    @Test
    public void devuelveFizzBuzzParaMultiplosDe3y5() {
        assertEquals("FizzBuzz", FizzBuzz.of(15));
        assertEquals("FizzBuzz", FizzBuzz.of(30));
    }

    @Test
    public void pruebaRango_1_a_20_tieneLosValoresEsperados() {
        String[] esperados = {
                "1","2","Fizz","4","Buzz",
                "Fizz","7","8","Fizz","Buzz",
                "11","Fizz","13","14","FizzBuzz",
                "16","17","Fizz","19","Buzz"
        };
        for (int i = 1; i <= 20; i++) {
            assertEquals(esperados[i-1], FizzBuzz.of(i));
        }
    }
}