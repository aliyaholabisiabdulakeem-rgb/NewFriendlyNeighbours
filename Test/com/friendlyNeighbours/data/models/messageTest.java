package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.ChatNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class messageTest {
    private message message;
    private Date date;
    @BeforeEach
    public void setUp() {
        date = new Date(); message = new message("Hello", date); }

    @Test
    public void testThatGetTextReturnsText() {
        assertEquals("Hello", message.getText());
    }
    @Test
    public void testThatSetTextUpdatesText() {
        message.setText("Hi"); assertEquals("Hi", message.getText());
    }
    @Test
    public void testThatGetTimeStampReturnsTimeStamp() {
        assertEquals(date, message.getTimeStamp());
    }
    @Test
    public void testThatSetTimeStampUpdatesTimeStamp() {
        Date d = new Date(); message.setTimeStamp(d); assertEquals(d, message.getTimeStamp());
    }
    @Test
    public void testThatMessageCanBeSent() {
        assertDoesNotThrow(() -> message.send());
    }
    @Test
    public void testThatTextIsNotNull() {
        assertNotNull(message.getText());
    }
    @Test
    public void testThatTextIsNotEmpty() {
        assertFalse(message.getText().isEmpty());
    }
    @Test
    public void testThatTimeStampIsNotNull() {
        assertNotNull(message.getTimeStamp());
    }
    @Test
    public void testThatDifferentMessagesHaveDifferentText() {
        message m2 = new message("Good morning", date);
        assertNotEquals(message.getText(), m2.getText());
    }
    @Test public void testThatSendThrowsChatNotFoundExceptionWhenTextIsNull() {
        message.setText(null);
        assertThrows(ChatNotFoundException.class, () -> message.send());
    }
}