package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.BillNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class reminderTest {
    private reminder reminder; private Date date;
    @BeforeEach
    public void setUp() {
        date = new Date();
        reminder = new reminder("Pay your bill", date);
    }

    @Test
    public void testThatGetMessageReturnsMessage() {
        assertEquals("Pay your bill", reminder.getMessage());
    }
    @Test
    public void testThatSetMessageUpdatesMessage() {
        reminder.setMessage("Rent is due"); assertEquals("Rent is due", reminder.getMessage());
    }
    @Test
    public void testThatGetDateReturnsDate() {
        assertEquals(date, reminder.getDate());
    }
    @Test
    public void testThatSetDateUpdatesDate() {
        Date d = new Date();
        reminder.setDate(d);
        assertEquals(d, reminder.getDate());
    }
    @Test
    public void testThatReminderCanBeSent() {
        assertDoesNotThrow(() -> reminder.send());
    }
    @Test
    public void testThatReminderCanBeReceived() {
        assertDoesNotThrow(() -> reminder.receive());
    }
    @Test
    public void testThatMessageIsNotNull() {
        assertNotNull(reminder.getMessage());
    }
    @Test
    public void testThatMessageIsNotEmpty() {
        assertFalse(reminder.getMessage().isEmpty());
    }
    @Test
    public void testThatDateIsNotNull() {
        assertNotNull(reminder.getDate());
    }
    @Test public void testThatSendThrowsBillNotFoundExceptionWhenMessageIsNull() {
        reminder.setMessage(null);
        assertThrows(BillNotFoundException.class, () -> reminder.send());
    }
}