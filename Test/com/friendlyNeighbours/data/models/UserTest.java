package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.InvalidLoginException;
import com.friendlyNeighbours.exceptions.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    private User user;

    @BeforeEach
    public void setUp() {
        user = new User("1", "Ada", "ada@mail.com", "1234");
    }

    @Test
    public void testThatGetUserIdReturnsUserId() {
        assertEquals("1", user.getUserId());
    }

    @Test
    public void testThatGetNameReturnsName() {
        assertEquals("Ada", user.getName());
    }

    @Test
    public void testThatGetEmailReturnsEmail() {
        assertEquals("ada@mail.com", user.getEmail());
    }

    @Test
    public void testThatGetPasswordReturnsPassword() {
        assertEquals("1234", user.getPassword());
    }

    @Test
    public void testThatSetNameUpdatesName() {
        user.setName("Bola");
        assertEquals("Bola", user.getName());
    }

    @Test
    public void testThatSetEmailUpdatesEmail() {
        user.setEmail("bola@mail.com");
        assertEquals("bola@mail.com", user.getEmail());
    }

    @Test
    public void testThatUserCanLoginWithValidEmailAndPassword() {
        assertTrue(user.login());
    }

    @Test
    public void testThatLoginThrowsInvalidLoginExceptionWhenPasswordIsNull() {
        user.setPassword(null);
        assertThrows(InvalidLoginException.class, () -> user.login());
    }

    @Test
    public void testThatLoginThrowsUserNotFoundExceptionWhenUserIdIsNull() {
        user.setUserId(null);
        assertThrows(UserNotFoundException.class, () -> user.login());
    }

    @Test
    public void testThatUserCanLogout() {
        assertDoesNotThrow(() -> user.logout());
    }
}