public class StandardMembership extends Membership {

    public StandardMembership(long memberShipId, long memberId) {
        super(memberShipId, memberId, "StandardMembership");
    }


    @Override
    public int getCost() {
        return 50;
    }

    @Override
    public int maxBooks() {
        return 5;
    }

    @Override
    public double overdueFinePerDay() {
        return 1.0;
    }
}
