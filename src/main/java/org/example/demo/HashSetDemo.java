package org.example.demo;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
//        intSetDemo();
        Set<Student> studentSet=new HashSet<>();
        studentSet.add(new Student("Gourav","16"));
        studentSet.add(new Student("Rahul","27"));
        studentSet.add(new Student("Rahul","27"));
        studentSet.add(new Student("Rahul","27"));

        studentSet.add(new Student("Rahul Dravid","IN9"));
        studentSet.add(new Student("Rahul","Rahul Bose"));
        studentSet.add(new Student("Rahul","Rahul Goutam Buddhadeb's son"));
        studentSet.add(new Student("Gourav","Gourav Chakraborty"));
        studentSet.add(new Student("Gourav","16"));
        System.out.println(studentSet);
    }

    private static void intSetDemo() {
        Set<Integer> intSet=new HashSet<>();
        intSet.addAll(List.of(1,2,3,4,5,3,4,5,90));
        System.out.println(intSet);
    }
}

class Student{
    String name;
    String id;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name) && Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        //return Objects.hash(name, id);
        return 5;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
}
