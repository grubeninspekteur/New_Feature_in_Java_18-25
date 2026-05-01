This course is the successor to my course _New Language Features in Java 9-17_. It is designed to
get you up to speed on the newest additions to the Java programming language since version 18 using
interactive tutorials right inside %IDE_NAME%.

## Prerequisites

You need the following to follow this course:

* Knowledge of Java up to version 17
* JDK version 25 or newer; you can use %IDE_NAME% to download one

## What this course covers...

* Convenient features simplifying writing Java code
* API additions
* Stream Gatherers
* Virtual Threads
* Pattern Matching
* HTTP Client and Server

## ...and what it doesn't

I assume the reader is working in an enterprise environment and thus only interested in
production-ready features. This means the course won't cover preview features or non-LTS features (
JDK 26 onwards), the foreign functions and memory API (successor to JNI), nor under-the-hood
advancements in garbage collection and memory layout.

## Things to know when upgrading to JDK 25

The Java language's backwards compatibility is tremendously backwards compatible. This isn't true
for the tooling, however, so changes in the JDK may require you to change your program or
parameters. Here are some gotchas when upgrading from 17 to 25, and which didn't fit neatly in the
other course sections.

### UTF-8 by default

[JEP 400](https://openjdk.org/jeps/400) made UTF-8 the default encoding. Up until then, the default
charset depended on the user environment. For example,

```java
new java.io.FileReader("hello.txt");
```

can produce different characters whether running on a Windows or Linux operating system, a US or
French locale, etc.

You should always specify the charset when reading characters from a stream. Basically any library
that does so should have overloads that take a _Charset_ as a parameter (like
_StandardCharsets.UTF_8_). If you can't change the code, or if you rely on the old behavior, you can
force backwards compatability by setting the file encoding to _COMPAT_ when running your program:

```
java -Dfile.encoding=COMPAT ...
```

The newer IO utilities ike _java.nio.file.Files_ already defaulted to UTF-8. If you're using them
exclusively, then there's no change.

Note that Java property files
have [already been defaulted to UTF-8 in Java 9](https://openjdk.org/jeps/226).

### Annotation processors not picked up by default

Annotation processors inspect annotate Java code and are primarily used to generate new code.
Examples are the [MapStruct](https://mapstruct.org/documentation/stable/reference/html/)
preprocessor
or [Hibernate metamodel generation](https://docs.hibernate.org/orm/5.3/topical/html_single/metamodelgen/MetamodelGenerator.html).

Up until JDK 23, annotation processors on the classpath were automatically picked up during
compilation. This [has been changed](https://inside.java/2024/06/18/quality-heads-up/) to require
explicit intent. Annotation processing is configured using the `-proc` compiler option for `javac`.

The important choices are:

* `-proc:full`: behaves like before and picks up annotation processors on the fly
* `-proc:none`: disabling annotation processing all together; the now default
* `-processor: specifying a comma-separated list of fully qualified class names of annotation
  processors to run

I recommend specifying annotation processors explicitly. In Maven, you can use [
`<annotationProcessorPaths>`](https://maven.apache.org/plugins/maven-compiler-plugin/compile-mojo.html#annotationProcessorPaths)
for that purpose. Consult the documentation of the library you want to use for examples.

### JEP 451: Prepare to Disallow the Dynamic Loading of Agents

[JEP 451](https://openjdk.org/jeps/451) warns when Java agents are loaded from the classpath. Just
like annotation processors, they will need to be specified explicitly in the future. Java agents are
powerful tools to instrument and modify Java code on the fly. One such example is
the [JaCoCo](https://www.eclemma.org/jacoco/trunk/doc/agent.html) agent for collecting code coverage
during tests.

For now, the JVM will only emit warnings, but to prepare for the future default, consider addressing
the warning by enabling agents explicitly now.

The configuration is a bit more elaborate than in the case of annotation processors since the jar
has to be specified;
see [this Mockito example](https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#mockito-instrumentation)
for configuring an agent during tests. If you need to add an agent in production, the `java` command
has to be amended. Please
consult [the documentation](https://docs.oracle.com/en/java/javase/25/docs/specs/man/java.html) for
details.

## Where to learn more

If you are interested in the newest features coming to Java, then there are multiple resources
available to you:

* [dev.java](https://dev.java/) is the official home for Java learning content (Oracle owns the
  .java TLD)
* [inside.java](https://inside.java/) goes deeper and presents blog posts, head-ups and similar
  content
* JetBrains' [Java Annotated Monthly](https://www.jetbrains.com/lp/jam/) is a highly recommended
  newsletter covering news from the Java ecosystem, including frameworks like Spring

## Disclosure on the use of generative AI

The course material and examples have been hand-crafted using the original source material (JEPs,
Java Docs, ...) to provide accuracy without hallucinations. Generative AI has been used for copy
editing, review, fixing the Gradle setup, and minor research.

## Where to report issues

You can report issues with the course at
its [GitHub repository](https://github.com/grubeninspekteur/New_Feature_in_Java_18-25).