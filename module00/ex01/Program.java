public class Program {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int nbr;
        int i = 2;

        System.out.print("-> ");
        nbr = scanner.nextInt();
        scanner.close();
        if (nbr <= 1) {
            System.err.println("ILLegalArgument");
            System.exit(-1);
        }
        while (i < nbr) {
            if (nbr % i == 0) {
                System.out.println("false "+ (i - 1));
                break;
            }
            if (i * i >= nbr) {
                System.out.println("true "+ (i - 1));
                break;
            }
            i++;
        }
    }
}
