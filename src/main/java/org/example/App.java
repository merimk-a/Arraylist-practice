package org.example;

import java.util.ArrayList;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Merim"));
        students.add(new Student("Ali"));
        students.add(new Student("Aiza"));
        students.add(new Student("Asya"));


        for (Student s : students) {
            System.out.println(s.name);
        }

        System.out.println("===============");
        students.remove(3);
        for (Student s : students) {
            System.out.println(s.name);
        }
        System.out.println("==============");
        boolean a = false;

        for (Student s : students) {
            if (s.name.equals("Ali")) {
                a = true;
                break;
            }
        }

        if (a) {
            System.out.println("Есть студент Ali");
        } else {
            System.out.println("Нет студента Ali");
}
    }
}
