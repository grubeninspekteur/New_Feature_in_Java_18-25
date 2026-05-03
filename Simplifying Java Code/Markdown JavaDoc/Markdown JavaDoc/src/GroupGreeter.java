import module java.base;

import org.jspecify.annotations.NonNull;

/// Greets a group of people individually, up to a certain number of people.
///
/// Each individual person will be named ("I welcome X, Y, Z, ..."), unless the number of people in
/// the group exceeds the number configured with [#setMaxNumberOfPeopleToGreet(int)] (defaults to
/// {@value #DEFAULT_CUTOFF}).
///
/// What happens if the number of people exceeds the cutoff depends on the selected
/// [CutoffStrategy]:
///
/// | Strategy  | Output if exceeded                            |
/// | --------- | --------------------------------------------- |
/// | INCLUSIVE | "I welcome everyone."                         |
/// | UNFAIR    | "I welcome Peter, Richie, and everyone else." |
///
/// Example usage:
///
/// ```java
/// var greeter = new GroupGreeter();
///
/// greeter.addName("Peter");
/// greeter.addName("Richie");
/// greeter.addName("Ruth");
/// greeter.addName("Steph");
///
/// greeter.setMaxNumberOfPeopleToGreet(2);
/// greeter.setCutoffStrategy(CutoffStrategy.UNFAIR);
///
/// IO.println(greeter.greet()); // "I welcome Peter, Richie, and everyone else"
/// ```
///
/// **Instances of this class are not thread-safe.**
public class GroupGreeter {

  /// The default maximum number of people that will be greeted.
  public static final int DEFAULT_CUTOFF = 10;
  private final List<String> names = new ArrayList<>();

  private int maxNumberOfPeopleToGreet = DEFAULT_CUTOFF;
  private CutoffStrategy cutoffStrategy = CutoffStrategy.INCLUSIVE;

  /// Configures the maximum number of people to greet by individual name.
  ///
  /// @param maxNumberOfPeopleToGreet the maximum number of people to greet individually
  /// @throws IllegalArgumentException if the number is < 0
  public void setMaxNumberOfPeopleToGreet(int maxNumberOfPeopleToGreet) {
    if (maxNumberOfPeopleToGreet < 0) {
      throw new IllegalArgumentException("maxNumberOfPeopleToGreet must be positive");
    }
    this.maxNumberOfPeopleToGreet = maxNumberOfPeopleToGreet;
  }

  /// Configures what happens when the number of people exceeds the [configured
  /// maximum][#setMaxNumberOfPeopleToGreet(int)].
  ///
  /// @param cutoffStrategy the cutoff strategy
  /// @throws NullPointerException if the argument is `null`
  public void setCutoffStrategy(CutoffStrategy cutoffStrategy) {
    Objects.requireNonNull(cutoffStrategy);
    this.cutoffStrategy = cutoffStrategy;
  }

  /// Adds a name to the list of persons to greet.
  ///
  /// @param name the person to greet
  public void addPerson(String name) {
    names.add(name);
  }

  /// Greets the people added to the greeter.
  ///
  /// @see #setMaxNumberOfPeopleToGreet(int)
  /// @see #setCutoffStrategy(CutoffStrategy)
  public String greet() {
    if (names.isEmpty()) {
      return "No one's here...?";
    } else if (names.size() < maxNumberOfPeopleToGreet) {
      if (names.size() == 1) {
        return "I welcome " + names.getFirst() + ".";
      } else {
        return joinNames(names);
      }
    } else {
      return switch (cutoffStrategy) {
        case INCLUSIVE -> "I welcome everyone.";
        case UNFAIR -> {
          var namesLimited = names.stream().limit(maxNumberOfPeopleToGreet);
          var everyoneElse = Stream.of("everyone else");
          yield joinNames(Stream.concat(namesLimited, everyoneElse).toList());
        }
      };
    }
  }

  private @NonNull String joinNames(List<String> names) {
    var joiner = new StringJoiner(", ");

    for (var i = 0; i < names.size() - 1; i++) {
      joiner.add(names.get(i));
    }
    return "I welcome " + joiner + ", and " + names.getLast() + ".";
  }

  /// What do to if the number of people exceeds the greeting cutoff value.
  public enum CutoffStrategy {
    /// Greets all as "everyone", do not mention individuals
    INCLUSIVE,
    /// Greet the first names explicitly, everyone else as "everone else"
    UNFAIR
  }
}