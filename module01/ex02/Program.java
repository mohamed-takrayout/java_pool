package module01.ex02;

public class Program {
    public static void main(String[] args) {
        UsersArrayList usersList = new UsersArrayList();

        User user1 = new User("Alice", 100);
        User user2 = new User("Bob", 200);
        User user3 = new User("Charlie", 300);

        usersList.addUser(user1);
        usersList.addUser(user2);
        usersList.addUser(user3);

        System.out.println("Total users: " + usersList.getUsersCount());
        System.out.println();

        System.out.println("Get by index 0:");
        System.out.println(usersList.getUserByIndex(0));
        System.out.println();

        System.out.println("Get by ID 1:");
        System.out.println(usersList.getUserById(1));
        System.out.println();

        System.out.println("Get by ID 2:");
        System.out.println(usersList.getUserById(2));
    }
}
