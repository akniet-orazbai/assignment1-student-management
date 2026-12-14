import java.util.Locale;

/** Driver program that demonstrates Student and Course. */
public class Main {

    public static void main(String[] args) {
        // 1. Create students
        Student[] students = {
                new Student("Aruzhan Sapar", "S001", "Software Engineering"),
                new Student("Dias Nurlan", "S002", "Computer Science"),
                new Student("Madina Serik", "S003", "Cyber Security"),
                new Student("Alikhan Bolat", "S004", "Big Data Analysis"),
                new Student("Dana Yerlan", "S005", "Media Technologies")
        };

        // 2. Modify GPAs and credits
        double[] gpas = {3.80, 3.20, 3.95, 2.90, 3.50};
        int[] credits = {60, 75, 55, 40, 68};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }

        // 3. Print details via toString()
        System.out.println("=== All Students ===");
        for (Student student : students) {
            System.out.println(student);
        }

        // 4. Create a course and insert students
        Course course = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", students.length);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        System.out.println("\n=== Course Summary ===");
        System.out.println(course);

        // 5. Course calculations
        System.out.println("\n=== Course Results ===");
        System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf(Locale.US, "Average GPA: %.2f%n", course.courseAverageGPA());

        // 6. Array processing
        System.out.println("\n=== Array Processing ===");
        Student top = getTopStudent(students);
        System.out.println("Highest GPA student: " + (top == null ? "none" : top.getName()));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        // 7. Error handling demonstration
        System.out.println("\n=== Error Handling ===");
        try {
            students[0].updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            students[0].addCredits(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            course.addStudent(students[0], 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    /** Returns the student with the highest GPA, or null if there is none. */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }
        return total;
    }
}
