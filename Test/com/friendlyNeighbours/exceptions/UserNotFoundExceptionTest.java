package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserNotFoundExceptionTest {

    private UserNotFoundException exception;

    @BeforeEach
    void setUp() {
        exception = new UserNotFoundException("User not found");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(UserNotFoundException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithUserIdInMessage() {
        UserNotFoundException ex = new UserNotFoundException("User with id 10 not found");
        assertTrue(ex.getMessage().contains("10"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }


    @Test
    void testDifferentMessagesAreNotEqual() {
        UserNotFoundException ex2 = new UserNotFoundException("User already deleted");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}