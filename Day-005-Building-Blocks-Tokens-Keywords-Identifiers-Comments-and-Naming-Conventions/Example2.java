// Day 005 · Building Blocks: Tokens, Keywords, Identifiers, Comments and Naming Conventions
// Javadoc comments and naming conventions in a small class
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    /** Maximum units in the first tariff slab. */
    static final int FIRST_SLAB_UNITS = 100;

    /**
     * Calculates the energy charge for a domestic consumer.
     *
     * @param units units consumed in the month
     * @return the energy charge in rupees
     */
    static double calculateEnergyCharge(int units) {
        if (units <= FIRST_SLAB_UNITS) {
            return units * 3.5;
        }
        return FIRST_SLAB_UNITS * 3.5 + (units - FIRST_SLAB_UNITS) * 5.0;
    }

    public static void main(String[] args) {
        int unitsConsumed = 180;            // camelCase variable
        double billAmount = calculateEnergyCharge(unitsConsumed);
        System.out.println("Bill for " + unitsConsumed + " units = Rs " + billAmount);
    }
}
