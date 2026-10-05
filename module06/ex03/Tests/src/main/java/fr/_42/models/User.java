package fr._42.models;

import java.util.Objects;

public class User {

    private Long identifier;
    private String login;
    private String password;
    private boolean isAuthenticated;

    public User() {

    }

    public User(Long identifier, String login, String password, boolean isAuthenticated) {
        this.identifier = identifier;
        this.login = login;
        this.password = password;
        this.isAuthenticated = isAuthenticated;
    }

    public Long getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Long identifier) {
        this.identifier = identifier;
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

    public boolean getIsAuthenticated() {
        return isAuthenticated;
    }

    public void setIsAuthenticated(boolean isAuthenticated) {
        this.isAuthenticated = isAuthenticated;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        User other = (User) obj;
        if (!identifier.equals(other.getIdentifier())) {
            return false;
        }
        if (!login.equals(other.getLogin())) {
            return false;
        }
        if (!password.equals(other.getPassword())) {
            return false;
        }
        return getIsAuthenticated() == other.getIsAuthenticated();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getIdentifier(), getLogin(), getPassword(), getIsAuthenticated());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User{");
        sb.append("identifier=").append(identifier);
        sb.append(", login=").append(login);
        sb.append(", password=").append(password);
        sb.append(", isAuthenticated=").append(isAuthenticated);
        sb.append('}');
        return sb.toString();
    }

}
