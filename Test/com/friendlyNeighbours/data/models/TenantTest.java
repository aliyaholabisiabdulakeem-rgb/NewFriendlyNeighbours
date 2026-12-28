package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class TenantTest {
    private Tenant tenant;
    @BeforeEach public void setUp() { tenant = new Tenant("2", "Ada", "ada@mail.com", "1234", "T1", "A1"); }

    @Test public void testThatGetTenantIdReturnsTenantId() { assertEquals("T1", tenant.getTenantId()); }
    @Test public void testThatSetTenantIdUpdatesTenantId() { tenant.setTenantId("T2"); assertEquals("T2", tenant.getTenantId()); }
    @Test public void testThatGetHouseNumberReturnsHouseNumber() { assertEquals("A1", tenant.getHouseNumber()); }
    @Test public void testThatSetHouseNumberUpdatesHouseNumber() { tenant.setHouseNumber("B2"); assertEquals("B2", tenant.getHouseNumber()); }
    @Test public void testThatTenantInheritsNameFromUser() { assertEquals("Ada", tenant.getName()); }
    @Test public void testThatTenantInheritsEmailFromUser() { assertEquals("ada@mail.com", tenant.getEmail()); }
    @Test public void testThatTenantCanLogin() { assertTrue(tenant.login()); }
    @Test public void testThatTenantCanLogout() { assertDoesNotThrow(() -> tenant.logout()); }
    @Test public void testThatTenantCanViewOutstandingPayment() {
        bill bill = new bill("January", 5000, new Date());
        assertDoesNotThrow(() -> tenant.viewOutstandingPayment(bill));
    }
    @Test public void testThatViewOutstandingPaymentThrowsBillNotFoundExceptionWhenBillIsNull() {
        assertThrows(BillNotFoundException.class, () -> tenant.viewOutstandingPayment(null));
    }
    @Test public void testThatTenantCanViewPaymentHistory() { assertDoesNotThrow(() -> tenant.viewPaymentHistory()); }
    @Test public void testThatTenantCanReportMaintenance() {
        maintenanceIssue issue = new maintenanceIssue("Leaking tap", "PENDING");
        assertDoesNotThrow(() -> tenant.reportMaintenance(issue));
    }
    @Test public void testThatReportMaintenanceThrowsMaintenanceIssueNotFoundExceptionWhenIssueIsNull() {
        assertThrows(MaintenanceIssueNotFoundException.class, () -> tenant.reportMaintenance(null));
    }
    @Test public void testThatTenantCanChat() {
        chat chat = new chat();
        assertDoesNotThrow(() -> tenant.chat(chat));
    }
}