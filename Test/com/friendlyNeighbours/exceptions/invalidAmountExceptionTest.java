package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidAmountExceptionTest {

    private InvalidAmountException exception;

    @BeforeEach
    void setUp() {
        exception = new InvalidAmountException("Invalid amount");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Invalid amount", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(InvalidAmountException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithAmountInMessage() {
        InvalidAmountException ex = new InvalidAmountException("Amount -500 is invalid");
        assertTrue(ex.getMessage().contains("-500"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        InvalidAmountException ex2 = new InvalidAmountException("Amount cannot be zero");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}