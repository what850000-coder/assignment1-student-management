public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error: Index " + index + " is out of bounds!");
        }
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
        if (students.length == 0) {
            return null;
        }
        Student topCreditsStudent = null;
        int maxCredits = -1;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].getCredits() > maxCredits) {
                maxCredits = students[i].getCredits();
                topCreditsStudent = students[i];
            }
        }
        return topCreditsStudent;
    }

    @Override
    public String toString() {
        return "Course: " + courseName + " | Instructor: " + instructor + " | Capacity: " + students.length;
    }
}
