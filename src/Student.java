import java.util.Locale;

/**
 * Represents a single student. All fields are private (data hiding),
 * and every change goes through a method that validates the value.
 */
public final class Student {
    private static final double MIN_GPA = 0.0;
    private static final double MAX_GPA = 4.0;
    private static final double HONORS_GPA = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // ---------- Setters ----------

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public void setGpa(double gpa) {
        if (Double.isNaN(gpa) || gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0, got: " + gpa);
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative: " + credits);
        }
        this.credits = credits;
    }

    // ---------- Behaviour ----------

    /** Increases the total earned credits. */
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Added credits must be positive, got: " + c);
        }
        credits += c;
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /** A student is an honors student if GPA is 3.5 or higher. */
    public boolean isHonors() {
        return gpa >= HONORS_GPA;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                name, id, major, gpa, credits, isHonors() ? "yes" : "no");
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }
}
