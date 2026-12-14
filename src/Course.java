import java.util.Locale;

/**
 * A course that holds an array of Student objects (a "has-a" relationship).
 */
public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got: " + size);
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    /** Places a student into a free position of the array. */
    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is outside 0.." + (students.length - 1));
        }
        if (students[index] != null) {
            throw new IllegalStateException("Position " + index + " is already taken");
        }
        students[index] = s;
    }

    /** Average GPA of enrolled students, or 0.0 if the course is empty. */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** Student with the most credits, or null if the course is empty. */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student student : students) {
            if (student != null && (best == null || student.getCredits() > best.getCredits())) {
                best = student;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder summary = new StringBuilder();
        summary.append("Course: ").append(courseName)
                .append(" | Instructor: ").append(instructor)
                .append(" | Capacity: ").append(students.length)
                .append('\n');
        for (int i = 0; i < students.length; i++) {
            String entry = students[i] == null ? "(empty)" : students[i].toString();
            summary.append("  [").append(i).append("] ").append(entry).append('\n');
        }
        summary.append(String.format(Locale.US, "Average GPA: %.2f", courseAverageGPA()));
        return summary.toString();
    }
}
