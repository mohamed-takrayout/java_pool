package fr._42.reflection.classes;

import java.util.StringJoiner;

public class User {

    private String firstName;
    private String lastName;
    private int height;

    public User() {
        this("Default first name", "Default last name", 0);
    }

    public User(String firstName, String lastName, int height) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.height = height;
    }

    public int grow(int value) {
        height += value;
        return height;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", "User[", "]").add("firstName='" + firstName + "'")
                .add("lastName='" + lastName + "'").add("height=" + height).toString();
    }
}
