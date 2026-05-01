package example;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.common.collect.Multimap;
import example.Task.Student;
import org.junit.jupiter.api.Test;

public class Tests {

  @Test
  public void testSolution() {
    var studentList = "John Doe; Jane Doe; ; Foo Bar";
    Multimap<String, Task.Student> result = Task.createMap(studentList);
    assertThat(result.get("Doe")).as("Input: " + studentList)
        .containsExactlyInAnyOrder(new Student("John", "Doe"), new Student("Jane", "Doe"));
    assertThat(result.get("Bar")).as("Input: " + studentList)
        .containsExactlyInAnyOrder(new Student("Foo", "Bar"));
  }
}