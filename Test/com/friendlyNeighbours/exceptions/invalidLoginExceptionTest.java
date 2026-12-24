package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidLoginExceptionTest {

    private InvalidLoginException exception;

    @BeforeEach
    void setUp() {
        exception = new InvalidLoginException("Invalid email or password");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Invalid email or password", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(InvalidLoginException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithEmailInMessage() {
        InvalidLoginException ex = new InvalidLoginException("Invalid login for test@mail.com");
        assertTrue(ex.getMessage().contains("test@mail.com"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        InvalidLoginException ex2 = new InvalidLoginException("Account locked");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}