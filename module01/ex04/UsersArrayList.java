package module01.ex04;

public class UsersArrayList implements UsersList {
    User[] users;
    private int countUsers;


    public UsersArrayList(){
        this.users = new User[10];
        this.countUsers = 0;
    }
    /**
     * @param name
     * @param balance
     */
    @Override
    public void addUser(String name, int balance) {
        if (users.length <= getUsersNumber()){
            User[] tmpUsersArray = new User[users.length + (users.length / 2)];
            System.arraycopy(users, 0, tmpUsersArray, 0, getUsersNumber());
            users = tmpUsersArray;
        }
        users[getUsersNumber()] = new User(name, balance);
        setCountUsers(getCountUsers() + 1);
    }

    /**
     * @param id
     * @return User by its identifier
     */
    @Override
    public User getUserById(int id) {
        if(id > getUsersNumber())
            throw new UserNotFoundException("you are trying to get non exist user with ID : " + id);
        for(User user : users)
        {
            if (user == null)
                break ;
            if(user.getIdentifier() == id)
                return user;
        }
        throw new UserNotFoundException("Hmmm!!! the id you entered seems not exist in the users list even if its id in the range of users!!!!");
    }

    /**
     * @param index 
     * @return
     */
    @Override
    public User getUserByIndex(int index) {
        if (index >= getUsersNumber())
            throw new UserNotFoundException("You are trying to access non existed User with Index : " + index);
        return users[index];
    }

    @Override
    public int getUsersNumber(){
        return getCountUsers();
    }

    public int capacity(){
        return users.length;
    }

    /**
    * getters
    * */
    private int getCountUsers(){
        return countUsers;
    }
    /**
    * setters
    * */
    private void setCountUsers(int countUsers){
        this.countUsers = countUsers;
    }
}
