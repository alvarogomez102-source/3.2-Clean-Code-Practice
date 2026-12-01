/**
 * Current library policy: a cheap first week, a dearer rate afterwards,
 * a discount for members and a cap on the final amount.
 */
public class StandardFinePolicy implements FinePolicy {
    private static final int FIRST_TIER_DAYS = 7;
    private static final double FIRST_TIER_DAILY_RATE = 0.50;
    private static final double SECOND_TIER_DAILY_RATE = 1.00;
    private static final double MEMBER_MULTIPLIER = 0.80;
    private static final double MAX_FINE = 20;

    @Override
    public double fineFor(Loan loan) {
        double fine = baseFine(loan.daysLate());
        if (loan.member()) {
            fine = fine * MEMBER_MULTIPLIER;
        }
        return Math.min(fine, MAX_FINE);
    }

    private double baseFine(int daysLate) {
        if (daysLate <= 0) {
            return 0;
        }
        if (daysLate <= FIRST_TIER_DAYS) {
            return daysLate * FIRST_TIER_DAILY_RATE;
        }
        return FIRST_TIER_DAYS * FIRST_TIER_DAILY_RATE
            + (daysLate - FIRST_TIER_DAYS) * SECOND_TIER_DAILY_RATE;
    }
}
