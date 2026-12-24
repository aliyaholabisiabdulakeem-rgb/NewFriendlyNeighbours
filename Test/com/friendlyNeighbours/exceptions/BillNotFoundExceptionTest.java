package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BillNotFoundExceptionTest {

    private BillNotFoundException exception;

    @BeforeEach
    void setUp() {
        exception = new BillNotFoundException("Bill not found");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Bill not found", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(BillNotFoundException.class, () -> {throw exception;});
    }

    @Test
    void testExceptionWithBillIdInMessage() {
        BillNotFoundException ex = new BillNotFoundException("Bill with id 101 not found");
        assertTrue(ex.getMessage().contains("101"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        BillNotFoundException exception2 = new BillNotFoundException("Bill already paid");
        assertNotEquals(exception.getMessage(), exception2.getMessage());
    }
}