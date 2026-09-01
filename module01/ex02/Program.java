package ex02;

public class Program {
    public static void main(String[] args) {
        UsersArrayList usersList = new UsersArrayList();

        User user1 = new User("A", 100);
        User user2 = new User("B", 200);
        User user3 = new User("C", 300);

        usersList.add(user1);
        usersList.add(user2);
        usersList.add(user3);

        System.out.println("Total users: " + usersList.getSize());
        System.out.println();
        System.out.println("Get by index 0:");
        System.out.println(usersList.getByIndex(0));
        System.out.println();
        System.out.println("Get by ID 1:");
        System.out.println(usersList.getById(1));
        System.out.println();

        System.out.println("Get by ID 2:");
        System.out.println(usersList.getById(2));
        System.out.println("------------------------------------------------------");
        try {
            System.out.println("Get by Index 4:");
            System.out.println(usersList.getByIndex(4));
        } catch (UserNotFoundException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("------------------------------------------------------");
        try {
            System.out.println("Get by ID 4:");
            System.out.println(usersList.getById(4));
        } catch (UserNotFoundException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("------------------------------------------------------");
        usersList.add(new User("D", 400));
        usersList.add(new User("E", 500));
        usersList.add(new User("F", 600));
        usersList.add(new User("G", 700));
        usersList.add(new User("H", 800));
        usersList.add(new User("I", 900));
        usersList.add(new User("J", 1000));
        usersList.add(new User("K", 1100));
        System.out.println("the size of the list is: " + usersList.getSize());
    }
}
