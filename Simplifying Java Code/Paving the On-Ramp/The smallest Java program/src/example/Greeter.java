package example;

public class Greeter {
  private final String name;

  public Greeter(String name) {
    this.name = name;
  }

  public void sayHello() {
    IO.println("Hello, " + this.name);
  }
}
