The [java.lang.IO](psi_element://java.lang.IO) class has been introduced to simplify a common task
in beginner programs: writing to and reading from the console.

You can write to the console with [print](psi_element://java.lang.IO#print)
or [println](psi_element://java.lang.IO#println), and read
with [readln](psi_element://java.lang.IO#readln).

Since IO resides in the _java.lang_ package, it is automatically imported everywhere. Thus, I
recommend replacing any existing `System.out.println()` in your code with the more concise
`IO.println()`.

## Task

Write a Java program using IO methods that reads a number from standard input and prints its square after "It's square number is ":

```terminaloutput
Please enter an integer number: 4
It's square number is 16
```

You don't need to handle noninteger/empty inputs.