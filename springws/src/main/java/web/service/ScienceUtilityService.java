package web.service;

/**
 * Utility class for science-related calculations.
 */
public class ScienceUtilityService {

    /**
     * Private constructor to prevent instantiation.
     */
	private ScienceUtilityService() {
	    // prevents instantiation
	}


    /**
     * Calculates the force using Newton's Second Law.
     * F = m * a (Force = Mass * Acceleration)
     *
     * @param mass The mass of the object in kilograms.
     * @param acceleration The acceleration in m/s².
     * @return The force in Newtons (N).
     * @throws IllegalArgumentException if mass or acceleration is negative.
     */
    public static double calculateForce(double mass, double acceleration) {
        if (mass < 0) {
            throw new IllegalArgumentException("Mass cannot be negative.");
        } else if (acceleration < 0) {
            throw new IllegalArgumentException("Acceleration cannot be negative.");
        }
        return mass * acceleration;
    }
}