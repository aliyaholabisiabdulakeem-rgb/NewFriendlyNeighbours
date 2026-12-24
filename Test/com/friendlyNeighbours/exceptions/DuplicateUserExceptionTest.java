package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DuplicateUserExceptionTest {

    private DuplicateUserException exception;

    @BeforeEach
    void setUp() {
        exception = new DuplicateUserException("User already exists");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("User already exists", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(DuplicateUserException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithEmailInMessage() {
        DuplicateUserException ex = new DuplicateUserException("User with email test@mail.com already exists");
        assertTrue(ex.getMessage().contains("test@mail.com"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        DuplicateUserException ex2 = new DuplicateUserException("Phone number already exists");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}