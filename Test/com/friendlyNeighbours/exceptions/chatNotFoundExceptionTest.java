package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChatNotFoundExceptionTest {

    private ChatNotFoundException exception;

    @BeforeEach
    void setUp() {
        exception = new ChatNotFoundException("Chat not found");
    }

    @Test
    void testExceptionMessage() {
        assertEquals("Chat not found", exception.getMessage());
    }

    @Test
    void testExceptionIsThrown() {
        assertThrows(ChatNotFoundException.class, () -> {
            throw exception;
        });
    }

    @Test
    void testExceptionWithChatIdInMessage() {
        ChatNotFoundException ex = new ChatNotFoundException("Chat with id 55 not found");
        assertTrue(ex.getMessage().contains("55"));
    }

    @Test
    void testExceptionMessageIsNotNull() {
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDifferentMessagesAreNotEqual() {
        ChatNotFoundException exception2 = new ChatNotFoundException("Chat already deleted");
        assertNotEquals(exception.getMessage(), exception2.getMessage());
    }
}