package module01.tests.ex02;

import module01.ex02.User;
import module01.ex02.UserNotFoundException;
import module01.ex02.UsersArrayList;
import module01.ex02.UsersList;

public class Ex02Tests {
    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " Expected=" + expected + " Actual=" + actual);
        }
    }

    private static void testAddUserAndGetCount() {
        UsersList users = new UsersArrayList();
        User user1 = new User("Alice", 100);
        User user2 = new User("Bob", 200);

        assertEquals(0, users.getUsersCount(), "Initial count should be 0");

        users.addUser(user1);
        assertEquals(1, users.getUsersCount(), "Count should be 1 after adding one user");

        users.addUser(user2);
        assertEquals(2, users.getUsersCount(), "Count should be 2 after adding two users");
    }

    private static void testGetUserById() {
        UsersList users = new UsersArrayList();
        User user1 = new User("Alice", 100);
        User user2 = new User("Bob", 200);

        users.addUser(user1);
        users.addUser(user2);

        User retrieved1 = users.getUserById(user1.getIdentifier());
        assertEquals(user1.getName(), retrieved1.getName(), "Retrieved user name should match");

        User retrieved2 = users.getUserById(user2.getIdentifier());
        assertEquals(user2.getName(), retrieved2.getName(), "Retrieved user name should match");
    }

    private static void testGetUserByIndex() {
        UsersList users = new UsersArrayList();
        User user1 = new User("Alice", 100);
        User user2 = new User("Bob", 200);
        User user3 = new User("Charlie", 300);

        users.addUser(user1);
        users.addUser(user2);
        users.addUser(user3);

        User retrieved0 = users.getUserByIndex(0);
        assertEquals(user1.getName(), retrieved0.getName(), "User at index 0 should be Alice");

        User retrieved1 = users.getUserByIndex(1);
        assertEquals(user2.getName(), retrieved1.getName(), "User at index 1 should be Bob");

        User retrieved2 = users.getUserByIndex(2);
        assertEquals(user3.getName(), retrieved2.getName(), "User at index 2 should be Charlie");
    }

    private static void testArrayGrowth() {
        UsersList users = new UsersArrayList();

        // Add 15 users to trigger array growth (initial capacity is 10)
        for (int i = 0; i < 15; i++) {
            users.addUser(new User("User" + i, i * 100));
        }

        assertEquals(15, users.getUsersCount(), "Should have 15 users after adding 15");

        // Verify all users are accessible
        for (int i = 0; i < 15; i++) {
            User user = users.getUserByIndex(i);
            assertTrue(user != null, "User at index " + i + " should not be null");
        }
    }

    private static void testGetUserByIdNotFound() {
        UsersList users = new UsersArrayList();
        User user1 = new User("Alice", 100);
        users.addUser(user1);

        try {
            users.getUserById(999);
            throw new AssertionError("Should throw UserNotFoundException for non-existent ID");
        } catch (UserNotFoundException e) {
            assertTrue(true, "Correctly threw UserNotFoundException");
        }
    }

    private static void testGetUserByIndexOutOfBounds() {
        UsersList users = new UsersArrayList();
        User user1 = new User("Alice", 100);
        users.addUser(user1);

        try {
            users.getUserByIndex(5);
            throw new AssertionError("Should throw UserNotFoundException for out of bounds index");
        } catch (UserNotFoundException e) {
            assertTrue(true, "Correctly threw UserNotFoundException for out of bounds");
        }
    }

    private static void testGetUserByIndexNegative() {
        UsersList users = new UsersArrayList();
        User user1 = new User("Alice", 100);
        users.addUser(user1);

        try {
            users.getUserByIndex(-1);
            throw new AssertionError("Should throw UserNotFoundException for negative index");
        } catch (UserNotFoundException e) {
            assertTrue(true, "Correctly threw UserNotFoundException for negative index");
        }
    }

    public static void main(String[] args) {
        testAddUserAndGetCount();
        testGetUserById();
        testGetUserByIndex();
        testArrayGrowth();
        testGetUserByIdNotFound();
        testGetUserByIndexOutOfBounds();
        testGetUserByIndexNegative();
        System.out.println("ex02 tests passed");
    }
}
