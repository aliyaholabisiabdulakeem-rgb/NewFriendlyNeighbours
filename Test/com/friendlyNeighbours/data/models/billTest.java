package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.InvalidAmountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class billTest {
    private bill bill; private Date date;
    @BeforeEach public void setUp() { date = new Date(); bill = new bill("January", 5000, date); }

    @Test public void testThatGetMonthReturnsMonth() { assertEquals("January", bill.getMonth()); }
    @Test public void testThatSetMonthUpdatesMonth() { bill.setMonth("February"); assertEquals("February", bill.getMonth()); }
    @Test public void testThatGetAmountReturnsAmount() { assertEquals(5000, bill.getAmount()); }
    @Test public void testThatSetAmountUpdatesAmount() { bill.setAmount(6000); assertEquals(6000, bill.getAmount()); }
    @Test public void testThatGetDueDateReturnsDueDate() { assertEquals(date, bill.getDueDate()); }
    @Test public void testThatSetDueDateUpdatesDueDate() { Date d = new Date(); bill.setDueDate(d); assertEquals(d, bill.getDueDate()); }
    @Test public void testThatBillCanBeGenerated() { assertDoesNotThrow(() -> bill.generate()); }
    @Test public void testThatBillCanBeViewed() { assertDoesNotThrow(() -> bill.view()); }
    @Test public void testThatMonthIsNotNull() { assertNotNull(bill.getMonth()); }
    @Test public void testThatAmountIsGreaterThanZero() { assertTrue(bill.getAmount() > 0); }
    @Test public void testThatSetAmountThrowsInvalidAmountExceptionWhenAmountIsZero() {
        assertThrows(InvalidAmountException.class, () -> bill.setAmount(0));
    }
    @Test public void testThatCreatingBillWithNegativeAmountThrowsInvalidAmountException() {
        assertThrows(InvalidAmountException.class, () -> new bill("March", -100, date));
    }
}