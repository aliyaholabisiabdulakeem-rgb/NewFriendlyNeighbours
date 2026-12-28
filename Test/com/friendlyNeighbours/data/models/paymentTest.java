package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class paymentTest {
    private payment payment; private Date date;
    @BeforeEach public void setUp() { date = new Date(); payment = new payment(5000, date, "SUCCESS"); }

    @Test public void testThatGetAmountReturnsAmount() { assertEquals(5000, payment.getAmount()); }
    @Test public void testThatSetAmountUpdatesAmount() { payment.setAmount(6000); assertEquals(6000, payment.getAmount()); }
    @Test public void testThatGetDateReturnsDate() { assertEquals(date, payment.getDate()); }
    @Test public void testThatSetDateUpdatesDate() { Date d = new Date(); payment.setDate(d); assertEquals(d, payment.getDate()); }
    @Test public void testThatGetStatusReturnsStatus() { assertEquals("SUCCESS", payment.getStatus()); }
    @Test public void testThatSetStatusUpdatesStatus() { payment.setStatus("PENDING"); assertEquals("PENDING", payment.getStatus()); }
    @Test public void testThatPaymentCanBeRecorded() { assertDoesNotThrow(() -> payment.record()); }
    @Test public void testThatPaymentCanBeUpdated() { assertDoesNotThrow(() -> payment.update()); }
    @Test public void testThatRecordThrowsPaymentFailedExceptionWhenStatusIsFailed() {
        payment.setStatus("FAILED");
        assertThrows(PaymentFailedException.class, () -> payment.record());
    }
    @Test public void testThatUpdateThrowsPaymentFailedExceptionWhenStatusIsFailed() {
        payment.setStatus("FAILED");
        assertThrows(PaymentFailedException.class, () -> payment.update());
    }
    @Test public void testThatSetAmountThrowsInvalidAmountExceptionWhenAmountIsNegative() {
        assertThrows(InvalidAmountException.class, () -> payment.setAmount(-100));
    }
    @Test public void testThatCreatingPaymentWithZeroAmountThrowsInvalidAmountException() {
        assertThrows(InvalidAmountException.class, () -> new payment(0, date, "SUCCESS"));
    }
}