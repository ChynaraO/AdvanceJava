package com.example.L105;

import java.util.*;
class Student{
    int age;
    String name;
public Student(int age, String name){
    this.age = age;
    this.name = name;
}
    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}

public class ComparatorVSComparable {
    public static void main(String[] args) {
        Comparator<Integer> com = new Comparator<Integer>() {

            public int compare(Integer i, Integer j) {
                if(i%10 > j%10)
                    return 1;
                else return -1;
            }
        };
        List<Integer> nums = new ArrayList<>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);
//        Collections.sort(nums);
        //if wee want to use our own logic
        //sort by the last digit

        Collections.sort(nums, com);
        System.out.println(nums);

        Comparator<Student> comparator = (i,  j)-> {
//                if(i.age > j.age)
//                    return 1;
//                else return -1;
            return i.age > j.age ? 1: -1;
        };
        List<Student> students = new ArrayList<>();
        students.add(new Student(31, "Chynara"));
        students.add(new Student(22, "Aidana"));
        students.add(new Student(23, "Altynai"));
        Collections.sort(students, comparator);
        System.out.println(students);

    }
}
