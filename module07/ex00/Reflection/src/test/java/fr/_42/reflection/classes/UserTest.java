package fr._42.reflection.classes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void defaultConstructorInitializesDefaultValues() {
        assertEquals("User[firstName='Default first name', lastName='Default last name', height=0]",
                new User().toString());
    }

    @Test
    void constructorAndGrowUpdateUser() {
        User user = new User("Ada", "Lovelace", 165);

        assertEquals(170, user.grow(5));
        assertEquals("User[firstName='Ada', lastName='Lovelace', height=170]", user.toString());
    }
}
