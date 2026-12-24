package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MaintenanceIssueNotFoundExceptionTest {

    private MaintenanceIssueNotFoundException exception;

    @BeforeEach
    void setUp() {
        exception = new MaintenanceIssueNotFoundException("Maintenance issue not found");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Maintenance issue not found", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(MaintenanceIssueNotFoundException.class, () -> { throw exception; });
    }

    @Test
    void testExceptionWithIssueIdInMessage() {
        MaintenanceIssueNotFoundException ex = new MaintenanceIssueNotFoundException("Maintenance issue with id 33 not found");
        assertTrue(ex.getMessage().contains("33"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        MaintenanceIssueNotFoundException ex2 = new MaintenanceIssueNotFoundException("Issue already resolved");
        assertNotEquals(exception.getMessage(), ex2.getMessage());
    }
}