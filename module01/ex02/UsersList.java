package module01.ex02;

public interface UsersList {
    void addUser(String name, int balance);
    User getUserById(int id);
    User getUserByIndex(int index);
    int getUsersNumber();
}
