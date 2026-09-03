package ex04;

public class UsersArrayList implements UsersList {
    private User[] users;
    private int size;

    public UsersArrayList() {
        this.users = new User[10];
        this.size = 0;
    }

    public void add(User user) {
        if (user == null) {
            System.err.println("Invalid User: User cannot be null");
            return;
        }
        if (size == users.length) {
            User[] newUsers = new User[size + size / 2];
            for (User u : users) {
                if (u != null) {
                    newUsers[u.getId() - 1] = u;
                }
            }
            users = newUsers;
        }
        users[size] = user;
        size++;
    }

    public User getById(int id) throws UserNotFoundException {
        for (int i = 0; i < size; i++) {
            if (users[i] != null && users[i].getId() == id) {
                return users[i];
            }
        }
        throw new UserNotFoundException("User with ID " + id + " not found");
    }

    public User getByIndex(int index) throws UserNotFoundException {
        if (index < 0 || index >= size) {
            throw new UserNotFoundException("Index " + index + " is out of bounds");
        }
        return users[index];
    }

    public int getSize() {
        return size;
    }
}
