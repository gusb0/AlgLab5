package lab5.level1;

public class Student {
    private String lastName;
    private int course;
    private String faculty;
    private int missedHours;

    public Student(String lastName, int course, String faculty, int missedHours) {
        this.lastName = lastName;
        this.course = course;
        this.faculty = faculty;
        this.missedHours = missedHours;
    }

    public String getLastName() { return lastName; }
    public int getCourse() { return course; }
    public String getFaculty() { return faculty; }
    public int getMissedHours() { return missedHours; }

    @Override
    public String toString() {
        return String.format("| %-12s | %-6d | %-10s | %-8d |",
                lastName, course, faculty, missedHours);
    }
}