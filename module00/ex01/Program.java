package module00.ex01;
import java.util.Scanner;

class Program {
    private static boolean isDivided(int nbr, int dividedBy){
        return (nbr % dividedBy == 0);
    }
    public static void main(String[] args){
        int nbr;
        int i;

        i = 2;
        try 
        {
            Scanner sc = new Scanner(System.in);
            System.out.print("->");
            nbr = sc.nextInt();
            if (nbr <= 1)
            {
                System.err.println("IllegalArgument");
                System.exit(-1);
            }
            while (i <= Math.round(Math.sqrt(nbr)))
            {
                if (isDivided(nbr, i)){
                    System.out.println("false "+ (i - 1));
                    break ;
                }
                if (i == Math.round(Math.sqrt(nbr)))
                {
                    System.out.println("true "+ (i - 1));
                }
                i++;
            }
        }
        catch (Exception e)
        {
            System.err.println("Exception Thrown message : "+ e.getMessage());
            System.exit(-1);
        }
    }
}