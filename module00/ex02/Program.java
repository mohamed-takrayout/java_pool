package module00.ex02;

import java.util.Scanner;

class Program {
    private static boolean isPrimeNumber(int nbr)
    {
        if (nbr <= 2)
            return false;
        for (int i = 2; i < Math.round(Math.sqrt(nbr)); i++)
        {
            if (Math.round(Math.sqrt(nbr)) % i == 0)
                return false;
        }
        return true;
    }
    private static int sumOfDigits(int nbr){
        int sum;

        sum = 0;
        while (nbr > 0){
            sum += nbr % 10;
            nbr = (nbr / 10); 
        }
        return sum;
    }
    public static void main(String args[]){
        int querie;
        int coffeRequests = 0;
        try {
            while (true){
                System.out.print("->");
                Scanner sc = new Scanner(System.in);
                querie = sc.nextInt();
                if (querie == 42)
                    break ;
                querie = sumOfDigits(querie);
                if (isPrimeNumber(querie))
                    coffeRequests++;
            }
            System.out.println("Count of coffee-request : "+ coffeRequests);
        } catch (Exception e) {
            System.err.format("Exception has been catched : ", e.getMessage());
        }
        
    }
}