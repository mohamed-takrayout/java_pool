package ex01;

public class Program {
    public static void main(String[] args) {
        User user1 = new User("A", 100L);
        User user2 = new User("B", 200L);
        User user3 = new User("C", 300L);
        User user4 = new User("D", 400L);

        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user3);
        System.out.println(user4);
    }
}
