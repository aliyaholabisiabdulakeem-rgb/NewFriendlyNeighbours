package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.ChatNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class chatTest {
    private chat chat;
    @BeforeEach
    public void setUp() {
        chat = new chat();

    }

    @Test
    public void testThatGetChatIdReturnsChatId() {
        assertEquals("C1", chat.getChatId());
    }
    @Test
    public void testThatSetChatIdUpdatesChatId() {
        chat.setChatId("C2");
        assertEquals("C2", chat.getChatId());
    }
    @Test
    public void testThatChatIdIsNotNull() {
        assertNotNull(chat.getChatId());
    }
    @Test
    public void testThatChatIdIsNotEmpty() {
        assertFalse(chat.getChatId().isEmpty());
    }
    @Test
    public void testThatMessageCanBeSent() {
        assertDoesNotThrow(() -> chat.sendMessage());
    }
    @Test
    public void testThatMessageCanBeViewed() {
        assertDoesNotThrow(() -> chat.viewMessage());
    }
    @Test
    public void testThatDifferentChatsHaveDifferentIds() {
        chat c2 = new chat();
        assertNotEquals(chat.getChatId(), c2.getChatId());
    }
    @Test
    public void testThatNewChatCanBeCreated() {
        assertNotNull(new chat());
    }
    @Test public void testThatSendMessageThrowsChatNotFoundExceptionWhenChatIdIsNull() {
        chat.setChatId(null);
        assertThrows(ChatNotFoundException.class, () -> chat.sendMessage());
    }
    @Test public void testThatViewMessageThrowsChatNotFoundExceptionWhenChatIdIsNull() {
        chat.setChatId(null);
        assertThrows(ChatNotFoundException.class, () -> chat.viewMessage());
    }
}