package aitu;

import java.util.Random;

public class StudentTest {
    public static void main(String[] args) {

        Student[] students = new Student[5];

        String[] firstnames = {"Gauhar", "Aisu", "Mumina", "Kamila", "Zhansaya"};
        String[] lastnames = {"Baimagambet", "Nurzhan", "Mukazhan", "Ahmadzada", "Yerkenova"};

        Random random = new Random();

        for (int i = 0; i < students.length; i++) {
            students[i] = new Student(firstnames[i], lastnames[i]);

            for (int j = 0; j < 5; j++) {
                double grade = 2.0 + (3.0 * random.nextDouble());
                students[i].addGrade(grade);
            }
        }

        System.out.println("ID Firstname Lastname Email GPA");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
