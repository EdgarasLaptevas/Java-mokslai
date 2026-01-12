abstract class Membership {

    private final long memberShipId;
    private final long memberId;
    private String membershipType;

    public Membership(long memberShipId, long memberId, String membershipType) {
        this.memberShipId = memberShipId;
        this.memberId = memberId;
        this.membershipType = membershipType;
    }

    public long getMemberShipId() {
        return memberShipId;
    }

    public long getMemberId() {
        return memberId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public abstract int getCost();

    public abstract int maxBooks();

    public abstract double overdueFinePerDay();

    @Override
    public String toString() {

        return this.membershipType + ", Cost: " + getCost() + ", Max Books: " + maxBooks();
    }
}
