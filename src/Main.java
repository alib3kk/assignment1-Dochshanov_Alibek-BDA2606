import java.util.Locale;

public class Main {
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
        Student s1 = new Student("Dias Akhmetov", "260101", "Big Data Analysis");
        Student s2 = new Student("Amina Serikbay", "260102", "Software Engineering");
        Student s3 = new Student("Nurlan Kassymov", "260103", "Computer Science");
        Student s4 = new Student("Madina Tolegen", "260104", "Cybersecurity");
        Student s5 = new Student("Timur Bekturov", "260105", "Big Data Analysis");

        s1.updateGPA(3.85);
        s1.addCredits(48);

        s2.updateGPA(3.40);
        s2.addCredits(28);

        s3.updateGPA(3.92);
        s3.addCredits(36);

        s4.updateGPA(3.15);
        s4.addCredits(24);

        s5.updateGPA(3.60);
        s5.addCredits(34);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("All Students:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        Course course = new Course("Object-Oriented Programming", "Nurlan Smagulov", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nCourse Summary:");
        System.out.println(course);
        System.out.printf(Locale.US, "Course Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest Credit Student: " + course.highestCreditStudent());

        System.out.println("\nArray Processing Results:");
        System.out.println("Top GPA Student: " + getTopStudent(students));
        System.out.println("Honors Students Count: " + countHonors(students));
        System.out.println("Total Credits Earned: " + totalCredits(students));
    }
}