import static org.assertj.core.api.Assertions.assertThat;

import javax.swing.JFrame;
import org.junit.jupiter.api.Test;

public class Tests {
  @Test
  public void testSolution() {
    var frame = Screen.createFrame();
    assertThat(frame.getContentPane().getComponents()).hasSize(2);
  }
}