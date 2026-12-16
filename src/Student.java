// Student: Dochshanov Alibek | Group: BDA-2606

// Represents a single student and keeps GPA and credits within valid bounds.
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            this.name = "Unknown";
        }

        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
        } else {
            this.id = "N/A";
        }

        if (major != null && !major.trim().isEmpty()) {
            this.major = major.trim();
        } else {
            this.major = "Undeclared";
        }

        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            System.out.println("Invalid name.");
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
        } else {
            System.out.println("Invalid student ID.");
        }
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major != null && !major.trim().isEmpty()) {
            this.major = major.trim();
        } else {
            System.out.println("Invalid major.");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Invalid credits value: " + credits);
        }
    }

    // Only positive credit amounts can be added.
    public void addCredits(int c) {
        if (c > 0) {
            this.credits += c;
        } else {
            System.out.println("Credits to add must be positive: " + c);
        }
    }

    // Standard 4.0 GPA scale check.
    public void updateGPA(double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0) {
            this.gpa = newGPA;
        } else {
            System.out.println("Invalid GPA value: " + newGPA);
        }
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "', major='" + major
                + "', gpa=" + gpa + ", credits=" + credits + "}";
    }
}
