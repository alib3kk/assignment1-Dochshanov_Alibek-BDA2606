import java.util.Locale;

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size < 0) {
            System.out.println("Invalid course capacity. Setting size to 0.");
            this.students = new Student[0];
        } else {
            this.students = new Student[size];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Cannot add null student.");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Index out of bounds: " + index);
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student maxStudent = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (maxStudent == null || students[i].getCredits() > maxStudent.getCredits()) {
                    maxStudent = students[i];
                }
            }
        }

        return maxStudent;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                enrolled++;
            }
        }

        return String.format(Locale.US,
                "Course{name='%s', instructor='%s', enrolled=%d/%d, avgGPA=%.2f}",
                courseName, instructor, enrolled, students.length, courseAverageGPA());
    }
}