package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.MaintenanceIssueNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class maintenanceIssueTest {
    private maintenanceIssue issue;
    @BeforeEach public void setUp() { issue = new maintenanceIssue("Leaking tap", "PENDING"); }

    @Test public void testThatGetDescriptionReturnsDescription() { assertEquals("Leaking tap", issue.getDescription()); }
    @Test public void testThatSetDescriptionUpdatesDescription() { issue.setDescription("Broken door"); assertEquals("Broken door", issue.getDescription()); }
    @Test public void testThatGetStatusReturnsStatus() { assertEquals("PENDING", issue.getStatus()); }
    @Test public void testThatSetStatusUpdatesStatus() { issue.setStatus("IN_PROGRESS"); assertEquals("IN_PROGRESS", issue.getStatus()); }
    @Test public void testThatIssueCanBeReported() { assertDoesNotThrow(() -> issue.report()); }
    @Test public void testThatIssueCanBeResolved() { issue.resolve(); assertEquals("RESOLVED", issue.getStatus()); }
    @Test public void testThatDescriptionIsNotNull() { assertNotNull(issue.getDescription()); }
    @Test public void testThatStatusIsNotNull() { assertNotNull(issue.getStatus()); }
    @Test public void testThatReportThrowsMaintenanceIssueNotFoundExceptionWhenDescriptionIsNull() {
        issue.setDescription(null);
        assertThrows(MaintenanceIssueNotFoundException.class, () -> issue.report());
    }
    @Test public void testThatResolveThrowsMaintenanceIssueNotFoundExceptionWhenDescriptionIsNull() {
        issue.setDescription(null);
        assertThrows(MaintenanceIssueNotFoundException.class, () -> issue.resolve());
    }
}