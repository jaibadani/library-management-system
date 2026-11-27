public class Student extends Member {
    public Student(String memberCode, String memberName) {
        super(memberCode, memberName);
    }

    public int getItemLimit() {
        return 3;
    }

    public int getLoanDuration() {
        return 14;
    }

    public boolean hasCapacity(int count) {
        return count < getItemLimit();
    }
}
