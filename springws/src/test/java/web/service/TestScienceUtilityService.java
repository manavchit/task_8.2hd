package web.service;

import org.junit.Test;
import java.lang.reflect.Constructor;

import static org.junit.Assert.*;

/**
 * Unit tests for ScienceUtilityService to ensure 100% line and branch coverage.
 */
public class TestScienceUtilityService {
	

    @Test
    public void testCalculateForce_ValidInputs() {
        assertEquals(20.0, ScienceUtilityService.calculateForce(4.0, 5.0), 0.001);
    }

    @Test
    public void testCalculateForce_PositiveMassPositiveAcceleration() {
        assertEquals(6.0, ScienceUtilityService.calculateForce(2.0, 3.0), 0.001);
    }

    @Test
    public void testCalculateForce_ZeroMassOrAcceleration() {
        assertEquals(0.0, ScienceUtilityService.calculateForce(0.0, 5.0), 0.001);
        assertEquals(0.0, ScienceUtilityService.calculateForce(5.0, 0.0), 0.001);
        assertEquals(0.0, ScienceUtilityService.calculateForce(0.0, 0.0), 0.001);
    }

    @Test
    public void testCalculateForce_NegativeMass() {
        IllegalArgumentException thrown = assertThrows(
            IllegalArgumentException.class,
            () -> ScienceUtilityService.calculateForce(-2.0, 3.0)
        );
        assertEquals("Mass cannot be negative.", thrown.getMessage());
    }

    @Test
    public void testCalculateForce_NegativeAcceleration() {
        IllegalArgumentException thrown = assertThrows(
            IllegalArgumentException.class,
            () -> ScienceUtilityService.calculateForce(2.0, -3.0)
        );
        assertEquals("Acceleration cannot be negative.", thrown.getMessage());
    }

    @Test
    public void testCalculateForce_BothNegative() {
        IllegalArgumentException thrown = assertThrows(
            IllegalArgumentException.class,
            () -> ScienceUtilityService.calculateForce(-1.0, -1.0)
        );
        assertEquals("Mass cannot be negative.", thrown.getMessage());
    }

    @Test
    public void testCalculateForce_ZeroMassNegativeAcceleration() {
        IllegalArgumentException thrown = assertThrows(
            IllegalArgumentException.class,
            () -> ScienceUtilityService.calculateForce(0.0, -2.0)
        );
        assertEquals("Acceleration cannot be negative.", thrown.getMessage());
    }

    @Test
    public void testCalculateForce_SmallDecimalValues() {
        assertEquals(0.0002, ScienceUtilityService.calculateForce(0.01, 0.02), 0.000001);
    }

    @Test
    public void testCalculateForce_LargeValues() {
        double result = ScienceUtilityService.calculateForce(1e9, 2e9);
        assertEquals(2e18, result, 1e10);
    }
    @Test
    public void testPrivateConstructor() throws Exception {
        Constructor<ScienceUtilityService> constructor =
            ScienceUtilityService.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        Object instance = constructor.newInstance();
        assertNotNull(instance); // Optional, just to exercise the object
    }
    @Test
    public void testClassLoads() {
        Class<?> clazz = ScienceUtilityService.class;
        assertNotNull(clazz);
    }



}