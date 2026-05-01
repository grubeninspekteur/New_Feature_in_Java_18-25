import static java.lang.Integer.parseInt;

public class Task {
  public static void main() {
    var value = IO.readln("Please enter an integer number: ");
    var squared = parseInt(value) * parseInt(value);
    IO.println("It's square number is %d".formatted(squared));
  }
}