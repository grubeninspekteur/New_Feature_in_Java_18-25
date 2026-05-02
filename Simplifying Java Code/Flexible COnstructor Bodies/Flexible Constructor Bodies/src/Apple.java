import java.util.Objects;

public class Apple extends Fruit {

  public Apple(String variant) {
    super(addAppleSuffix(Objects.requireNonNull(variant)));
  }

  private String addAppleSuffix(String variant) {
    return variant + " apple";
  }
}