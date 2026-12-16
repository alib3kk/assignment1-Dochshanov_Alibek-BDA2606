// Student: Dochshanov Alibek | Group: BDA-2606

public class Main {

    // Finds the student with the highest GPA in the array, skipping null slots.
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }

        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    // Counts how many students have honors standing (GPA >= 3.5).
    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    // Sums total credits across all non-null students in the array.
    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }

        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Alibek Dochshanov", "260412", "Big Data Analysis");
        Student s2 = new Student("Zhanel Kairatova", "260389", "Software Engineering");
        Student s3 = new Student("Beksultan Nurpeisov", "260517", "Computer Science");
        Student s4 = new Student("Arman Zhumabayev", "260294", "Cybersecurity");
        Student s5 = new Student("Sabina Kenzhebek", "260603", "Big Data Analysis");

        s1.updateGPA(3.82);
        s1.addCredits(45);

        s2.updateGPA(3.35);
        s2.addCredits(30);

        s3.updateGPA(3.94);
        s3.addCredits(36);

        s4.updateGPA(3.15);
        s4.addCredits(24);

        s5.updateGPA(3.64);
        s5.addCredits(39);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("All Students:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        // Capacity is 6 for 5 students so one slot stays null and tests partial-array handling.
        Course course = new Course("Object-Oriented Programming", "Askhat Mukanov", 6);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        double avgGpa = Math.round(course.courseAverageGPA() * 100.0) / 100.0;

        System.out.println("\nCourse Summary:");
        System.out.println(course);
        System.out.println("Course Average GPA: " + avgGpa);
        System.out.println("Highest Credit Student: " + course.highestCreditStudent());

        System.out.println("\nArray Processing Results:");
        System.out.println("Top GPA Student: " + getTopStudent(students));
        System.out.println("Honors Students Count: " + countHonors(students));
        System.out.println("Total Credits Earned: " + totalCredits(students));

        System.out.println("\nValidation Checks:");
        s1.updateGPA(4.5);
        s1.addCredits(-5);
        course.addStudent(s1, 10);
    }
}
