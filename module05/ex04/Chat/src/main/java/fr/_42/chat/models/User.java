package fr._42.chat.models;

import java.util.List;
import java.util.Objects;

public class User {

    private Long id;
    private String login;
    private String password;
    private List<Room> allRooms;
    private List<Room> userRooms;

    public User(Long id) {
        this.id = id;
    }

    public User(Long id, String login, String password, List<Room> allRooms, List<Room> userRooms) {
        this.allRooms = allRooms;
        this.id = id;
        this.login = login;
        this.password = password;
        this.userRooms = userRooms;
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Room> getAllRooms() {
        return allRooms;
    }

    public void setAllRooms(List<Room> allRooms) {
        this.allRooms = allRooms;
    }

    public List<Room> getUserRooms() {
        return userRooms;
    }

    public void setRooms(List<Room> userRooms) {
        this.userRooms = userRooms;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        User usr = (User) obj;
        return getId().equals(usr.getId()) && getLogin().equals(usr.getLogin()) && getPassword().equals(usr.getPassword()) && Objects.equals(getAllRooms(), usr.getAllRooms()) && Objects.equals(getUserRooms(), usr.getUserRooms());

    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getLogin(), getPassword(), getAllRooms(), getUserRooms());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User{");
        sb.append("id=").append(id);
        sb.append(", login=").append(login);
        sb.append(", password=").append(password);
        sb.append(", allRooms=").append(allRooms);
        sb.append(", userRooms=").append(userRooms);
        sb.append('}');
        return sb.toString();
    }

}
