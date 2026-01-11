package aitu;

import java.util.Arrays;

public class Group {
    private String title;
    private Student[] students;
    private int capacity;
    private int numberOfStudents;

    public Group() {
        this.title = "Default Group";
        this.capacity = 4;
        this.students = new Student[capacity];
        this.numberOfStudents = 0;
    }

    public Group(String title) {
        this.title = title;
        this.capacity = 4;
        this.students = new Student[capacity];
        this.numberOfStudents = 0;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public Student[] getStudents() {
        return Arrays.copyOf(students, numberOfStudents);
    }

    public void addStudent(Student student) {
        if (numberOfStudents >= capacity) {
            capacity *= 2;
            students = Arrays.copyOf(students, capacity);
        }
        students[numberOfStudents++] = student;
    }

    public double getAverageGpa() {
        if (numberOfStudents == 0) return 0.0;
        double sum = 0.0;
        for (int i = 0; i < numberOfStudents; i++) {
            sum += students[i].getGpa();
        }
        return sum / numberOfStudents;
    }

    public void printHallOfFame() {
        System.out.println("Hall of Fame:");
        for (int i = 0; i < numberOfStudents; i++) {
            if (students[i].isHonors()) {
                System.out.println(students[i]);
            }
        }
    }

    public boolean removeStudent(int id) {
        for (int i = 0; i < numberOfStudents; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < numberOfStudents - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[numberOfStudents - 1] = null;
                numberOfStudents--;
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Group: " + title + ", Number of Students: " + numberOfStudents
                + ", Average GPA: " + String.format("%.2f", getAverageGpa());
    }
}