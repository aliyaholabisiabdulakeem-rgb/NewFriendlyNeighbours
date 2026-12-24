package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LandLordNotFoundExceptionTest {

    private LandLordNotFoundException exception;

    @BeforeEach
    void setUp() {
        exception = new LandLordNotFoundException("LandLord not found");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("LandLord not found", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(LandLordNotFoundException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithLandLordIdInMessage() {
        LandLordNotFoundException ex = new LandLordNotFoundException("LandLord with id 5 not found");
        assertTrue(ex.getMessage().contains("5"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        LandLordNotFoundException ex2 = new LandLordNotFoundException("LandLord already exists");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}