package com.example.L104;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class MapClass {
    public static void main(String[] args) {
        //key values
//        Map<String, Integer> students = new HashMap();
        Map<String, Integer> students = new Hashtable<>();//synchronized
        students.put("Chynara", 56);
        students.put("Altynai", 66);
        students.put("Gulnara", 76);
        students.put("Aidana", 86);
        students.put("Aidana", 96);
        System.out.println(students);

        for (Map.Entry<String,Integer> s : students.entrySet()){

        }
        for(String key: students.keySet()){
            System.out.println(key + " : " + students.get(key));
        }
    }
}
