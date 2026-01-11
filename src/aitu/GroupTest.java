package aitu;

import java.util.Random;

public class GroupTest {
    public static void main(String[] args) {
        Group group = new Group("CS-101");

        String[] firstnames = {"Gauhar", "Aisu", "Mumina", "Kamila", "Dana", "Zhansaya"};
        String[] lastnames = {"Baimagambet", "Nurzhan", "Mukazhan", "Ahmadzada", "Mukhtarova", "Yerkenova"};
        Random random = new Random();

        for (int i = 0; i < firstnames.length; i++) {
            Student s = new Student(firstnames[i], lastnames[i]);

            for (int j = 0; j < 5; j++) {
                double grade = 2.0 + (3.0 * random.nextDouble());
                s.addGrade(grade);
            }
            group.addStudent(s);
        }

        System.out.println(group);

        group.printHallOfFame();

        boolean removed = group.removeStudent(250003);
        System.out.println("Student with ID 250003 removed: " + removed);

        System.out.println(group);
    }
}
