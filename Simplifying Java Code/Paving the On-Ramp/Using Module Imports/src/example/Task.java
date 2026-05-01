package example;

import module com.google.common;

public class Task {

  public static Multimap<String, Student> createMap(String studentList) {
    Multimap<String, Student> studentMap = HashMultimap.create();

    Splitter.on(";")
        .omitEmptyStrings()
        .trimResults()
        .split(studentList)
        .forEach(student -> {
          String[] parts = student.split(" ");
          studentMap.put(parts[1], new Student(parts[0], parts[1]));
        });

    return studentMap;
  }

  public record Student(String firstName, String lastName) {

  }
}