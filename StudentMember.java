public class StudentMember extends Member {

    private String course;
    private int semester;

    public StudentMember(int memberId, String name, String course, int semester) {
        super(memberId, name);
        this.course = course;
        this.semester = semester;
    }

    public String getCourse() {
        return course;
    }

    public int getSemester() {
        return semester;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getMemberId() + " | Name: " + getName()
                + " | Course: " + course + " | Semester: " + semester);
    }

    public double calculateFine(int daysLate) {
        return daysLate * 2.0;
    }

    public double calculateFine(int daysLate, boolean isRareBook) {
        if (isRareBook) {
            return daysLate * 5.0;
        }
        return daysLate * 2.0;
    }
}
