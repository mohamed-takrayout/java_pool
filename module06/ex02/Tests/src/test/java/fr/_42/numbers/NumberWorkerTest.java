package fr._42.numbers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

public class NumberWorkerTest {

    NumberWorker nbrWorker = new NumberWorker();

    @ParameterizedTest
    @ValueSource(ints = {3, 7, 11})
    @DisplayName("Test is number prime for prime numbers")
    public void isPrimeForPrimes(int number) {
        assertTrue(nbrWorker.isPrime(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 8, 12222222})
    @DisplayName("Test is number prime for not prime numbers")
    public void isPrimeForNotPrimes(int number) {
        assertFalse(nbrWorker.isPrime(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, -11})
    @DisplayName("Test is number prime for incorrect numbers")
    public void isPrimeForIncorrectNumbers(int number) {
        assertThrows(NumberWorker.IllegalNumberException.class, () -> {
            nbrWorker.isPrime(number);
        });
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data.csv")
    @DisplayName("Test digits numbers")
    public void digitsSum(int number, int sum) {
        assertEquals(sum, nbrWorker.digitsSum(number));
    }

}
