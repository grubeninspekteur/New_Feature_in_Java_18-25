Java 9 introduced the concept of _modules_, which is still not widely used in the industry to this
day, mainly because adoption among the thousands of Java libraries is still progressing. Java
modules are a complex topic, much so that an entire book has been written about it (Nicolai Parlog:
_The Java Module System_). In short, they are a much-needed unit of code above packages: you can
export packages for public consumption, while leaving internal ones closed for change, communicating
more clearly which parts of a library are public API.

In addition to the class path, there is also a module path from which dependencies can be read.
Since Java 9, the JDK has been split into Java modules that can be individually required, like
`java.desktop` or `java.xml`. Even if you put all your dependencies on the class path (the "old" and
default way), the JDK standard library will _always_ be put on the module path. Unless you
deliberately add compiler runtime options breaking encapsulation, you will not be able to refer to
internal classes like [sun.security.util.Debug](psi_element://sun.security.util.Debug).

## Importing everything from a module

You may be familiar with package wildcard imports: `import java.util.*` imports every class from the
package `java.util`. Module imports ([JEP 511](https://openjdk.org/jeps/511)) allow you to import
everything from _the entire module_:

```java
import module java.base;

class All {

  void example() {
    var strings = List.of("a", "b");
    var path = Path.of("/etc/java");
  }
}
```

`java.base` is a JDK module which contains the majority of the packages that you use on a daily
basis, like collections or I/O. It is also a module that every module implicitly depends on. As you
can see, you can use classes from the base module directly by importing it.

## Task

Use Guava's [Multimap](psi_element://com.google.common.collect.Multimap)
and [Splitter](psi_element://com.google.common.base.Splitter) to consume a semicolon separated list
of students and group them by (Western style) last name, without adding any additional imports. Your
input is a string like this:

`"Jack Miller;;  Jane Smith;Eddy Miller"`

The returned Multimap should be organized like this:

```text
Miller -> [Student(Jack, Miller), Student(Eddy, Miller)]
Smith -> [Student(Jane, Smith)
```

The order of values in the map is not significant.