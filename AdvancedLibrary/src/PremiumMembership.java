public class PremiumMembership extends Membership {
    public PremiumMembership(long memberShipId, long memberId) {
        super(memberShipId, memberId, "PremiumMembership");
    }

    @Override
    public int getCost() {
        return 100;
    }

    @Override
    public int maxBooks() {
        return 10;
    }

    @Override
    public double overdueFinePerDay() {
        return 0.5;
    }
}
