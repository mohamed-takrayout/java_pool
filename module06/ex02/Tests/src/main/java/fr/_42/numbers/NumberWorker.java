package fr._42.numbers;

public class NumberWorker {

    public NumberWorker() {

    }

    public boolean isPrime(int number) {
        if (number <= 1) {
            throw new IllegalNumberException("");
        }
        int i = 2;
        while (i < number && number % i != 0) {
            if (i * i >= number) {
                return true;
            }
            i++;
        }
        return false;
    }

    public int digitsSum(int number) {
        int sum = 0;
        int tmp = number;
        if (tmp < 0) {
            tmp = tmp * -1;
        }
        while (tmp > 0) {
            sum += tmp % 10;
            tmp /= 10;
        }
        return sum;
    }

    public static class IllegalNumberException extends RuntimeException {

        public IllegalNumberException(String message) {
            super(message);
        }
    }

}
