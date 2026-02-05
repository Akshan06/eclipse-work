package tuesday;

import java.util.*;
import java.util.stream.Collectors;

class Student {
    int rollNo;
    String name;
    String dept;
    int marks;

    public Student(int rollNo, String name, String dept, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    // Add getters if you want to use method references/comparators with methods
    public int getMarks() { return marks; }
    public String getName() { return name; }
}

public class Stream_Pro1 {
    public static void main(String[] args) {
        Student s1 = new Student(1, "back ", "ECE", 99);
        Student s2 = new Student(1, "to", "BTECH", 100);
        Student s3 = new Student(1, "friends", "ECE", 80);

        List<Student> list = new ArrayList<>();
        list.add(s1); list.add(s2); list.add(s3);

        List<Student> filterList = list.stream()
            .filter(s -> s.name.startsWith("f"))
            .collect(Collectors.toList());

        filterList.forEach(s -> System.out.println(s.rollNo + ":" + s.name));
        System.out.println("*****");

        // by marks ascending
        list.stream()
            .sorted(Comparator.comparingInt(s -> s.marks))
            .forEach(s -> System.out.println(s.name));
        System.out.println("*****");

        // by marks descending (using getter)
        list.stream()
            .sorted(Comparator.comparing(Student::getMarks).reversed())
            .forEach(s -> System.out.println(s.name));
        System.out.println("*****");

        // by name ascending (using getter)
        list.stream()
            .sorted((a, b) -> a.getName().compareTo(b.getName()))
            .forEach(s -> System.out.println(s.name));
        

        
        
        System.out.println("count students scroing more than 70");
        Long count=list.stream().filter(s->s.marks>=70).count();
        System.out.println(count);
        
        System.out.println("count students scroing more than 70");
        Optional<Student>opt1=list.stream().filter(s->s.marks>=70).count();
        System.out.println(opt1.get().name);
        
        list.stream().collect(
        		Collectors.groupingBy(Student::getDept,
        				Collectors.maxBy((a,b)->a.getMarks()-b.getMarks()));
        		
        for(Map.Entry<String,Optional<Student>>e:groupList.entrySet()) {
        	System.out.println(e.getKey(+":"+e.getValue));
        }
        System.out.println("LIMIT");
        list.stream().limit(3).forEach(s->System.out.println(s.name));
        System.out.println("DISTINCT");
        list.stream().distinct().forEach(s->System.out.println(s.name));       
        
    }
}