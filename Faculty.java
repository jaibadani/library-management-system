public class Faculty extends Member {
    public Faculty(String memberCode, String memberName) {
        super(memberCode, memberName);
    }

    public int getItemLimit() {
        return 5;
    }

    public int getLoanDuration() {
        return 30;
    }

    public boolean hasCapacity(int count) {
        return count < getItemLimit();
    }
}
