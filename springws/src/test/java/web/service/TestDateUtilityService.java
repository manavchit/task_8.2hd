package web.service;

import org.junit.Test;
import java.time.LocalDate;
import static org.junit.Assert.*;

public class TestDateUtilityService {

    // === getDateBefore() ===

    @Test
    public void testGetDateBefore_Valid() {
        assertEquals("2024-05-15", DateUtilityService.getDateBefore("2024-05-20", 5));
    }

    // === getDateAfter() ===

    @Test
    public void testGetDateAfter_Valid() {
        assertEquals("2024-05-25", DateUtilityService.getDateAfter("2024-05-20", 5));
    }

    // === parseDate() ===

    @Test
    public void testParseDate_Valid() {
        assertEquals(LocalDate.of(2024, 5, 20), DateUtilityService.parseDate("2024-05-20"));
    }

    // === isBeforeDate() ===

    @Test
    public void testIsBeforeDate_Equal() {
        LocalDate d = LocalDate.of(2024, 5, 20);
        assertFalse(DateUtilityService.isBeforeDate(d, d));
    }

    @Test
    public void testIsBeforeDate_Future() {
        assertFalse(DateUtilityService.isBeforeDate(
            LocalDate.of(2025, 1, 1),
            LocalDate.of(2024, 1, 1)
        ));
    }

    @Test
    public void testIsBeforeDate_Past() {
        assertTrue(DateUtilityService.isBeforeDate(
            LocalDate.of(2020, 1, 1),
            LocalDate.of(2025, 1, 1)
        ));
    }

    // === isBeforeCurrentDate() ===

    @Test
    public void testIsBeforeCurrentDate_Today() {
        assertFalse(DateUtilityService.isBeforeCurrentDate(LocalDate.now()));
    }

    @Test
    public void testIsBeforeCurrentDate_Past() {
        assertTrue(DateUtilityService.isBeforeCurrentDate(LocalDate.now().minusDays(1)));
    }

    @Test
    public void testIsBeforeCurrentDate_Future() {
        assertFalse(DateUtilityService.isBeforeCurrentDate(LocalDate.now().plusDays(1)));
    }

    // === calculateDaysBetween() ===

    @Test
    public void testCalculateDaysBetween_Normal() {
        assertEquals(5, DateUtilityService.calculateDaysBetween(
            LocalDate.of(2024, 5, 1),
            LocalDate.of(2024, 5, 6)
        ));
    }

    @Test
    public void testCalculateDaysBetween_SameDay() {
        assertEquals(0, DateUtilityService.calculateDaysBetween(
            LocalDate.of(2024, 5, 20),
            LocalDate.of(2024, 5, 20)
        ));
    }
}