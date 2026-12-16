public class Main {
    public static void main(String[] args) {
        System.out.println("=== Assignment 1: Student Management System ===");

        // Create students and update their credits and GPA
        Student s1 = new Student("Alice Johnson", "S101", "Computer Science");
        Student s2 = new Student("Bob Smith", "S102", "Software Engineering");
        Student s3 = new Student("Charlie Brown", "S103", "Data Science");
        Student s4 = new Student("Diana Prince", "S104", "Information Systems");
        Student s5 = new Student("Evan Wright", "S105", "Computer Science");

        s1.addCredits(15);
        s1.updateGPA(3.8);

        s2.addCredits(12);
        s2.updateGPA(3.2);

        s3.addCredits(18);
        s3.updateGPA(3.9);

        s4.addCredits(9);
        s4.updateGPA(3.4);

        s5.addCredits(14);
        s5.updateGPA(3.6);

        System.out.println("\n--- Students List ---");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        // Create course and add students
        Course course = new Course("CS201: Object-Oriented Programming", "Dr. Alan Turing", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println("\n--- Course Summary ---");
        System.out.println(course);
        System.out.println("Average Course GPA: " + String.format("%.2f", course.courseAverageGPA()));

        Student highestCreditInCourse = course.highestCreditStudent();
        if (highestCreditInCourse != null) {
            System.out.println("Highest Credit Student in Course: " +
                highestCreditInCourse.getName() + " (" + highestCreditInCourse.getCredits() + " credits)");
        }

        // Array processing tasks
        Student[] studentArray = {s1, s2, s3, s4, s5};

        System.out.println("\n--- Data Processing Tasks ---");
        Student topStudent = getTopStudent(studentArray);
        if (topStudent != null) {
            System.out.println("Top GPA Student: " + topStudent.getName() + " with GPA " + topStudent.getGpa());
        }

        System.out.println("Number of Honors Students: " + countHonors(studentArray));
        System.out.println("Total Credits Earned: " + totalCredits(studentArray));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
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
}
