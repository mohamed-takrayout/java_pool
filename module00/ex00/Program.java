public class Program {
    public static void main(String[] args) {
        int nbr = 749598;
        int sum = 0;

        sum += nbr % 10;
        nbr /= 10;
        sum += nbr % 10;
        nbr /= 10;
        sum += nbr % 10;
        nbr /= 10;
        sum += nbr % 10;
        nbr /= 10;
        sum += nbr % 10;
        nbr /= 10;
        sum += nbr % 10;
        nbr /= 10;
        System.out.println(sum);
    }
}