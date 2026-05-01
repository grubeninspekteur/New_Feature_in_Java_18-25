There is no sugarcoating it: Java is a verbose language and not very beginner-friendly.

Even a simple _Hello World_ requires declaring a class, having to specify a _Main_ method with
weird-looking `static` modifier and `String[] args` parameters, compiling the code with `javac` and
then running it with a separate `java` command. Java was the programming language my school taught
in computer science class (many decades ago), and I remember how our teacher wrote these arcane
symbols on the blackboard for us to copy verbatim, telling us to "not worry about it for now".
In university, we were first taught _Racket_ (a _Scheme_ dialect) instead of Java, because the
math-like functional programming concepts were much easier to teach and build upon.

If I were to teach a programming course at school today, I would probably pick Python for its
simpler syntax, or JavaScript for its low barrier-of-entry. Java is becoming an "endangered species"
in the classroom, which is why an ongoing process is simplyfing writing simple
programs – [_Paving the On-Ramp](https://openjdk.org/projects/amber/design-notes/on-ramp), as Java
language designer Brian Goetz calls it.

## A more concise _Hello World_

The file _Simple.java_ shows the result
of [JEP 512: Compact Source Files and Instance Main Methods](https://openjdk.org/jeps/512) Try
running it in the IDE, or right click the source folder and select Open In → Terminal, then run
`java Simple.java` – no compilation needed.

You'll notice:

* no class declaration – allowed for files in the unnamed package
* `public static` modifiers and program `args` omitted
* use of new `IO` convenience class; more about that in the next lesson

When running directly with the `java` command, imports will look for the natural directory
structure, and files in different folders will be automatically imported. This allows you to write
scripting utilities in Java without the need of a build tool like Maven or Gradle.

## Should you care as a professional?

_Yes._ These features are not only useful for beginners, but also make your Java code more easy to
read. 