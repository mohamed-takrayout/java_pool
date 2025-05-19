package  module00.ex00;

class Program{
    public static void main(String[] args){
        int sum = 0;
        int nbr = 479598;
        do {
            sum = sum + (nbr % 10);
            nbr = nbr / 10;
        } while (nbr > 0);
        System.out.println(sum);
    }
}