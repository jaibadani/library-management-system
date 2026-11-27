public abstract class Member {
    private final String memberCode;
    private final String memberName;

    public Member(String memberCode, String memberName) {
        this.memberCode = memberCode;
        this.memberName = memberName;
    }

    public String getCode() {
        return memberCode;
    }

    public String getName() {
        return memberName;
    }

    public abstract int getItemLimit();
    public abstract int getLoanDuration();
    public abstract boolean hasCapacity(int count);
}
