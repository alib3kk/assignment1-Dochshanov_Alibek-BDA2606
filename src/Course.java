// Student: Dochshanov Alibek | Group: BDA-2606

// Models a course containing a fixed-size array of Student objects (composition).
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName.trim();
        } else {
            this.courseName = "Unnamed Course";
        }

        if (instructor != null && !instructor.trim().isEmpty()) {
            this.instructor = instructor.trim();
        } else {
            this.instructor = "TBA";
        }

        if (size < 0) {
            System.out.println("Invalid course size: " + size + ". Setting size to 0.");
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

    // Inserts a student at the given slot after validating the object and array bounds.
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

    // Calculates average GPA across enrolled (non-null) students only.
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

    // Returns the student with the most earned credits, or null if the course is empty.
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

        double avg = Math.round(courseAverageGPA() * 100.0) / 100.0;
        return "Course{name='" + courseName + "', instructor='" + instructor
                + "', enrolled=" + enrolled + "/" + students.length
                + ", avgGPA=" + avg + "}";
    }
}
