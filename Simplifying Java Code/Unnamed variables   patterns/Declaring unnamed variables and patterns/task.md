Sometimes you don't care about variables, but you have to specify them anyway, for example because a
functional interface forces you to. With Java 9 the `_` identifier had been reserved for this
purpose; with [JEP 456: Unnamed Variables & Patterns](https://openjdk.org/jeps/456) you can finally
use it.

You can use `_` in many places when you don't need to refer to a variable or pattern (more about
patterns in a later lesson):

* variables in an enhanced for statement: `for (var _ : elements) {}`
* lambda parameters: `.executeInNewTransaction(_ -> {...})`
* try-with-resources statements: `try(var _ = Transaction.open()) {...}`
* pattern matching: `if (s instanceof Student(var _, var name) {}`

It cannot be used in method parameters; these always require names.

Needless to say, `_` cannot be referred to in your code; it truly means "forget about it".

## Task

%IDE_NAME% will mark places in your code where you can use unnamed variables and patterns. Replace
the use of the lambda parameter `k` and the pattern variable `title` in the example code using
IDE suggestions.