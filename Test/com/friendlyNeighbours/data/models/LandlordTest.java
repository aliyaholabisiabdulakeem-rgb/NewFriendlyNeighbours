package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class LandlordTest {
    private Landlord landlord;
    @BeforeEach public void setUp() { landlord = new Landlord("1", "Mr Ade", "ade@mail.com", "1234", "L1"); }

    @Test public void testThatGetLandlordIdReturnsLandlordId() { assertEquals("L1", landlord.getLandlordId()); }
    @Test public void testThatSetLandlordIdUpdatesLandlordId() { landlord.setLandlordId("L2"); assertEquals("L2", landlord.getLandlordId()); }
    @Test public void testThatLandlordInheritsNameFromUser() { assertEquals("Mr Ade", landlord.getName()); }
    @Test public void testThatLandlordInheritsEmailFromUser() { assertEquals("ade@mail.com", landlord.getEmail()); }
    @Test public void testThatLandlordCanLogin() { assertTrue(landlord.login()); }
    @Test public void testThatLandlordCanLogout() { assertDoesNotThrow(() -> landlord.logout()); }
    @Test public void testThatLandlordCanRegisterTenant() {
        Tenant tenant = new Tenant("2", "Ada", "ada@mail.com", "1234", "T1", "A1");
        assertDoesNotThrow(() -> landlord.registerTenant(tenant));
    }
    @Test public void testThatRegisterTenantThrowsTenantNotFoundExceptionWhenTenantIsNull() {
        assertThrows(TenantNotFoundException.class, () -> landlord.registerTenant(null));
    }
    @Test public void testThatRegisterTenantThrowsLandLordNotFoundExceptionWhenLandlordIdIsNull() {
        landlord.setLandlordId(null);
        Tenant tenant = new Tenant("2", "Ada", "ada@mail.com", "1234", "T1", "A1");
        assertThrows(LandLordNotFoundException.class, () -> landlord.registerTenant(tenant));
    }
    @Test public void testThatLandlordCanRecordPayment() { assertDoesNotThrow(() -> landlord.recordPayment(5000)); }
    @Test public void testThatRecordPaymentThrowsInvalidAmountExceptionWhenAmountIsZero() {
        assertThrows(InvalidAmountException.class, () -> landlord.recordPayment(0));
    }
    @Test public void testThatLandlordCanGenerateMonthlyBill() {
        bill bill = landlord.generateMonthlyBill("January", 5000, new Date());
        assertNotNull(bill); assertEquals(5000, bill.getAmount());
    }
    @Test public void testThatGenerateMonthlyBillThrowsInvalidAmountExceptionWhenAmountIsNegative() {
        assertThrows(InvalidAmountException.class, () -> landlord.generateMonthlyBill("January", -100, new Date()));
    }
    @Test public void testThatLandlordCanSendReminder() { assertDoesNotThrow(() -> landlord.sendReminder()); }
    @Test public void testThatSendReminderThrowsLandLordNotFoundExceptionWhenLandlordIdIsNull() {
        landlord.setLandlordId(null);
        assertThrows(LandLordNotFoundException.class, () -> landlord.sendReminder());
    }
}