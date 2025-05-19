package module01.ex00;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Program {
    public static void main(String[] args) {
        User alva = new User("alva", 7777L);
        User negro = new User("negro", 1L);


        System.out.println("Hello and welcome to transactions programme !");

        System.out.println(alva);
        System.out.println(negro);

        alva.makeTransaction(alva, 777L, Transaction.Category.CREDITS);
        negro.makeTransaction(alva, 777L, Transaction.Category.CREDITS);
        alva.makeTransaction(negro, 777L, Transaction.Category.CREDITS);
        System.out.println("After transaction");
        System.out.println(alva);
        System.out.println(negro);
    }
}