import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class Tests {

  private final PrintStream stdout = System.out;
  private final InputStream stdin = System.in;

  private final ByteArrayOutputStream output = new ByteArrayOutputStream();
  private static WritableInputStream input = new WritableInputStream();

  @BeforeEach
  void redirectIO() {
    System.setOut(new PrintStream(output, true));
    System.setIn(input);
  }

  @AfterEach
  void resetIO() throws Exception {
    output.close();
    System.setOut(stdout);
    System.setIn(stdin);
  }

  @ParameterizedTest
  @CsvSource(textBlock = """
      1, 1
      2, 4
      3, 9
      9, 81
      """)
  public void testValues(String input, String expected) throws Exception {
    setInput(input);

    Task.main();
    var result = output.toString();
    assertThat(result).contains("It's square number is " + expected);
  }

  private void setInput(String input) {
    this.input.setSource(input);
  }

  private static class WritableInputStream extends InputStream {

    private ByteArrayInputStream source = new ByteArrayInputStream(new byte[0]);

    @Override
    public int read() {
      return source.read();
    }

    @Override
    public void close() throws IOException {
      super.close();
      source.close();
    }

    public void setSource(String input) {
      this.source = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
    }
  }
}