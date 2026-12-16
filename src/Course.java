/**
 * A course that holds a fixed-size array of students (composition).
 */
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got " + size);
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

    public int getCapacity() {
        return students.length;
    }

    /** Returns a copy so the internal array cannot be changed from outside. */
    public Student[] getStudents() {
        return students.clone();
    }

    /**
     * Puts a student into the given position of the array.
     * Returns true if the student was added, false otherwise.
     */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-" + (students.length - 1) + ").");
            return false;
        }
        if (students[index] != null) {
            System.out.println("Error: position " + index + " is already taken by " + students[index].getName() + ".");
            return false;
        }
        students[index] = s;
        return true;
    }

    /** Number of filled positions in the array. */
    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    /** Average GPA of all enrolled students, 0.0 if the course is empty. */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** Student with the most credits, or null if the course is empty. */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course: ").append(courseName)
          .append(" | Instructor: ").append(instructor)
          .append(" | Enrolled: ").append(getEnrolledCount()).append("/").append(students.length)
          .append(String.format(" | Average GPA: %.2f", courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append("\n  [").append(i).append("] ");
            sb.append(students[i] == null ? "(empty)" : students[i].toString());
        }
        return sb.toString();
    }
}
