package module01.ex02;

public class UsersArrayList implements UsersList {
    private User[] users;
    private int size;

    public UsersArrayList() {
        this.users = new User[10];
        this.size = 0;
    }

    @Override
    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (size == users.length) {
            User[] newUsers = new User[size + size / 2];
            System.arraycopy(users, 0, newUsers, 0, size);
            users = newUsers;
        }
        users[size] = user;
        size++;
    }

    @Override
    public User getUserById(int id) {
        for (int i = 0; i < size; i++) {
            if (users[i].getIdentifier() == id) {
                return users[i];
            }
        }
        throw new UserNotFoundException("User with ID " + id + " not found");
    }

    @Override
    public User getUserByIndex(int index) {
        if (index < 0 || index >= size) {
            throw new UserNotFoundException("Index " + index + " is out of bounds");
        }
        return users[index];
    }

    @Override
    public int getUsersCount() {
        return size;
    }
}
