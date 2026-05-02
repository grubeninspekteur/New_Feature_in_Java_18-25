import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class Tests {
  @Test
  public void testSolution() {
    assertThat(new Apple("Granny Smith").getName()).isEqualTo("Granny Smith apple");
  }
}