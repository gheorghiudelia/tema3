package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        ex1();
        ex2();
        ex3();
        ex4();
        ex5();
        ex6();
        ex7();
        ex8();
        ex9();
    }

    public static void ex1() {
        System.out.println("Ex 1: Student Namesgit remote set-url origin");

        ArrayList<String> names = new ArrayList<>();
        names.add("Andrei");
        names.add("Maria");
        names.add("Ion");
        names.add("Elena");
        names.add("Mihai");

        System.out.println("All names:");
        for (String name : names) {
            System.out.println(" - " + name);
        }
        String removed = names.remove(2);
        System.out.println("Removed 3rd name: " + removed);

        System.out.println("After removal:");
        for (String name : names) {
            System.out.println(" - " + name);
        }
        System.out.println();
    }
    public static void ex2()
    {
        System.out.println("Ex 2: Sum of Integers");
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(60);
        numbers.add(70);
        numbers.add(80);
        numbers.add(90);
        numbers.add(100);
        int sum = 0;
        for (int n : numbers)
        {
            sum += n;
        }
        double average = (double) sum / numbers.size();
        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println();
    }
    public static void ex3() {
        System.out.println("Ex 3: Reverse a list");
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("Original: " + list);

        int left = 0;
        int right = list.size() - 1;
        while (left < right) {
            int temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }

        System.out.println("Reversed: " + list);
        System.out.println();
    }
    public static void ex4() {
        System.out.println("Ex 4: Unique Words");
        String sentence = "the quick brown fox jumps over the lazy dog the fox is quick";
        String[] words = sentence.split(" ");
        Set<String> uniqueWords = new HashSet<>();
        for (String w : words) {
            uniqueWords.add(w);
        }
        System.out.println("Sentence: " + sentence);
        System.out.println("Total words: " + words.length);
        System.out.println("Unique words: " + uniqueWords);
        System.out.println("Unique count: " + uniqueWords.size());
        System.out.println();
    }
    public static void ex5() {
        System.out.println("Ex 5: Word Frequency");
        String input = "apple banana apple orange banana apple carrot";
        String[] words = input.split(" ");

        Map<String, Integer> frequency = new HashMap<>();
        for (String w : words) {
            if (frequency.containsKey(w)) {
                frequency.put(w, frequency.get(w) + 1);
            } else {
                frequency.put(w, 1);
            }
        }
        System.out.println("Input: " + input);
        System.out.println("Frequencies:");
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(" " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();
    }

    public static void ex6() {
        System.out.println("Ex 6: Phone Book");

        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Andrei","0712345678");
        phoneBook.put("Maria","0723456789");
        phoneBook.put("Ion","0734567890");
        phoneBook.put("Elena","0745678901");

        String searchName = "Maria";
        if (phoneBook.containsKey(searchName)) {
            System.out.println(searchName + "'s phone: " + phoneBook.get(searchName));
        } else {
            System.out.println(searchName + " not found.");
        }
        String missing = "George";
        if (phoneBook.containsKey(missing)) {
            System.out.println(missing + "'s phone: " + phoneBook.get(missing));
        } else {
            System.out.println(missing + " not found.");
        }

        System.out.println("All entries:");
        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            System.out.println(" " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();
    }
    public static void ex7() {
        System.out.println("Ex 7: Students Management");

        List<Student> students = new ArrayList<>();
        students.add(new Student("Andrei", 8));
        students.add(new Student("Maria",  10));
        students.add(new Student("Ion",    6));
        students.add(new Student("Elena",  9));
        students.add(new Student("Mihai",  7));

        System.out.println("All students:");
        for (Student s : students) {
            System.out.println(" " + s);
        }
        Student top = students.get(0);
        for (int i = 1; i < students.size(); i++) {
            if (students.get(i).getGrade() > top.getGrade()) {
                top = students.get(i);
            }
        }
        System.out.println("Student with highest grade: " + top);
        System.out.println();
    }
    public static void ex8() {
        System.out.println("Ex 8: Sort Students");

        List<Student> students = new ArrayList<>();
        students.add(new Student("Andrei", 8));
        students.add(new Student("Maria",  10));
        students.add(new Student("Ion",    6));
        students.add(new Student("Elena",  9));
        students.add(new Student("Mihai",  7));

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                return a.getName().compareTo(b.getName());
            }
        });
        System.out.println("Sorted by name (alphabetically):");
        for (Student s : students) {
            System.out.println(" " + s);
        }

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                return b.getGrade() - a.getGrade();
            }
        });

        System.out.println("Sorted by grade (descending):");
        for (Student s : students) {
            System.out.println(" " + s);
        }
        System.out.println();
    }

    public static void ex9() {
        System.out.println("Ex 9: Remove Duplicates");

        List<Student> students = new ArrayList<>();
        students.add(new Student("Andrei", 8));
        students.add(new Student("Maria",  10));
        students.add(new Student("Andrei", 8));
        students.add(new Student("Ion",    6));
        students.add(new Student("Maria",  10));
        students.add(new Student("Elena",  9));
        students.add(new Student("Ion",    6));

        System.out.println("Original list (with duplicates):");
        for (Student s : students) {
            System.out.println(" " + s);
        }
        System.out.println("Total: " + students.size());

        Set<Student> unique = new LinkedHashSet<>(students);
        List<Student> deduplicated = new ArrayList<>(unique);

        System.out.println("After removing duplicates:");
        for (Student s : deduplicated) {
            System.out.println(" " + s);
        }
        System.out.println("Total: " + deduplicated.size());
        System.out.println();
    }
}