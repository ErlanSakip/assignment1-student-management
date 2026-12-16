/**
 * Driver program: creates students, puts them into a course
 * and runs the array processing tasks.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("===== 1. Creating students =====");
        Student[] students = {
                new Student("Aruzhan Bekova", "230101", "Big Data Analysis"),
                new Student("Daniyar Omarov", "230102", "Software Engineering"),
                new Student("Madina Seitkali", "230103", "Cybersecurity"),
                new Student("Nurlan Zhakupov", "230104", "Big Data Analysis"),
                new Student("Aigerim Tulegen", "230105", "Computer Science"),
                new Student("Timur Akhmetov", "230106", "Media Technologies")
        };
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\n===== 2. Updating GPA and credits =====");
        double[] gpas = {3.72, 2.95, 3.50, 3.10, 3.88, 2.40};
        int[] credits = {60, 45, 52, 70, 58, 30};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }
        students[3].addCredits(6); // extra summer course
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\n===== 3. Invalid data handling =====");
        try {
            students[0].updateGPA(4.7);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            students[1].addCredits(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new Student("", "230199", "Physics");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n===== 4. Course =====");
        Course course = new Course("Object-Oriented Programming", "Dr. Serik Nurpeisov", 5);
        for (int i = 0; i < 5; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(students[5], 5);   // out of range
        course.addStudent(students[5], 2);   // position taken
        course.addStudent(null, 0);          // null student

        System.out.println(course);
        System.out.println("\nHighest credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n===== 5. Student array processing =====");
        System.out.println("Top student (highest GPA): " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }

    /** Returns the student with the highest GPA, or null for an empty array. */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /** Counts students with GPA >= 3.5. */
    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /** Sums the credits of all students in the array. */
    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
