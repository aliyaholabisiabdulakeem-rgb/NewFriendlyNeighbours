package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentFailedExceptionTest {

    private PaymentFailedException exception;

    @BeforeEach
    void setUp() {
        exception = new PaymentFailedException("Payment failed");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Payment failed", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(PaymentFailedException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithPaymentIdInMessage() {
        PaymentFailedException ex = new PaymentFailedException("Payment with id 99 failed");
        assertTrue(ex.getMessage().contains("99"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        PaymentFailedException ex2 = new PaymentFailedException("Insufficient balance");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}