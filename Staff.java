public class Staff extends Member {
    public Staff(String memberCode, String memberName) {
        super(memberCode, memberName);
    }

    public int getItemLimit() {
        return 4;
    }

    public int getLoanDuration() {
        return 21;
    }

    public boolean hasCapacity(int count) {
        return count < getItemLimit();
    }
}
