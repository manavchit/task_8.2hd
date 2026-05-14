package web.service;

public class MathQuestionService {

    /**
     * Calculate Q1 result.
     * @param number1
     * @param number2
     * @return
     */
    public static double q1Addition(String number1, String number2) {
        return Double.valueOf(number1) + Double.valueOf(number2);
    }

    /**
     * Calculate Q2 result.
     * @param number1
     * @param number2
     * @return
     */
    public static double q2Subtraction(String number1, String number2) {
        return Double.valueOf(number1) - Double.valueOf(number2);
    }

    /**
     * Calculate Q3 result.
     * @param number1
     * @param number2
     * @return
     */
    public static double q3Multiplication(String number1, String number2) {
        return Double.valueOf(number1) * Double.valueOf(number2);
    }
}