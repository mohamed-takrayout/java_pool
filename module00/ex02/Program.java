public class Program {
    private static boolean isPrime(int nbr) {
        int i = 2;
        while (i < nbr) {
            if (nbr % i == 0) {
                return false;
            }
            if (i * i >= nbr) {
                break;
            }
            i++;
        }
        return true;
    }

    private static int sum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int query;
        int coffeCount = 0;

        do {
            System.out.print("-> ");
            query = scanner.nextInt();
            if (query <= 1) {
                continue;
            }
            if (isPrime(sum(query))) {
                coffeCount++;
            }
        } while (query != 42);
        System.out.println("Count of coffee-request : "+ coffeCount);
        scanner.close();
    }
}
