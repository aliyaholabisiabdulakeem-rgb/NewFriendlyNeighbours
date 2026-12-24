package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TenantNotFoundExceptionTest {

    private TenantNotFoundException exception;

    @BeforeEach
    void setUp() {
        exception = new TenantNotFoundException("Tenant not found");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Tenant not found", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(TenantNotFoundException.class, () -> {
            throw exception;
        });
    }

    @Test
    void testExceptionWithTenantIdInMessage() {
        TenantNotFoundException ex = new TenantNotFoundException("Tenant with id 21 not found");
        assertTrue(ex.getMessage().contains("21"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        TenantNotFoundException ex2 = new TenantNotFoundException("Tenant already moved out");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}