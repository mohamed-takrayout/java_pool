package _42.spring.service.models;

import java.util.Objects;
import java.util.regex.Pattern;

public final class User {

    private Long identifier;
    private String email;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public User() {

    }

    public User(Long identifier, String email) throws MalformedEmailException {
        this.identifier = identifier;
        setEmail(email);
    }

    public Long getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Long identifier) {
        this.identifier = identifier;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws MalformedEmailException {
        if (!EMAIL_PATTERN.matcher(email.strip()).matches()) {
            throw new MalformedEmailException("The email should not be malformed");
        }
        this.email = email;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getIdentifier(), getEmail());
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
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        return Objects.equals(this.identifier, other.identifier);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User{");
        sb.append("identifier=").append(identifier);
        sb.append(", email=").append(email);
        sb.append('}');
        return sb.toString();
    }

    public static final class MalformedEmailException extends Exception {

        public MalformedEmailException(String message) {
            super(message);
        }
    }
}
