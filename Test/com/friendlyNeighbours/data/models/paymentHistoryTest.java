package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.InvalidAmountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class paymentHistoryTest {
    private paymentHistory history; private Date date;
    @BeforeEach public void setUp() { date = new Date(); history = new paymentHistory(15000, date); }

    @Test public void testThatGetTotalPaidReturnsTotalPaid() { assertEquals(15000, history.getTotalPaid()); }
    @Test public void testThatSetTotalPaidUpdatesTotalPaid() { history.setTotalPaid(20000); assertEquals(20000, history.getTotalPaid()); }
    @Test public void testThatGetDatePaidReturnsDatePaid() { assertEquals(date, history.getDatePaid()); }
    @Test public void testThatSetDatePaidUpdatesDatePaid() { Date d = new Date(); history.setDatePaid(d); assertEquals(d, history.getDatePaid()); }
    @Test public void testThatHistoryCanBeViewed() { assertDoesNotThrow(() -> history.viewHistory()); }
    @Test public void testThatHistoryCanBeUpdated() { assertDoesNotThrow(() -> history.updateHistory()); }
    @Test public void testThatTotalPaidIsNotNegative() { assertTrue(history.getTotalPaid() >= 0); }
    @Test public void testThatDatePaidIsNotNull() { assertNotNull(history.getDatePaid()); }
    @Test public void testThatSetTotalPaidThrowsInvalidAmountExceptionWhenAmountIsNegative() {
        assertThrows(InvalidAmountException.class, () -> history.setTotalPaid(-100));
    }
    @Test public void testThatCreatingHistoryWithNegativeAmountThrowsInvalidAmountException() {
        assertThrows(InvalidAmountException.class, () -> new paymentHistory(-100, date));
    }
}