package fr._42.chat.models;

import java.util.List;
import java.util.Objects;

public class User {

    private Long id;
    private String login;
    private String password;
    private List<Chatroom> allRooms;
    private List<Chatroom> userRooms;

    public User(Long id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getLogin(), getPassword(), getAllRooms(), getUserRooms());
    }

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<Chatroom> getAllRooms() {
        return allRooms;
    }

    public void setAllRooms(List<Chatroom> allRooms) {
        this.allRooms = allRooms;
    }

    public List<Chatroom> getUserRooms() {
        return userRooms;
    }

    public void setRooms(List<Chatroom> userRooms) {
        this.userRooms = userRooms;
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
