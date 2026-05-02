An object's constructor should guard an object against invalid inputs by running validation logic.
It is also the place to perform any initializing mutations on inputs, such as creating a defensive
copy of collections.

Up until now, the `super()` call to a parent class had to be the first statement in a child class's
constructor. This made it awkward to perform such logic, require the help of static helper methods
and hard to read calls inside method
arguments.

[JEP 513: Flexible Constructor Bodies](https://openjdk.org/jeps/513) changed this.
It is now legal for statements inside a constructor to be above the `super()` call, provided they
don't reference the object under construction. You can call static methods, but you can't reference
instance variables, instance methods, or `this`.

The example code doesn't compile because `addAppleSuffix()` is an instance method. Try changing it
to a static method, and then use the _Introduce variable_ refactoring action
(&shortcut:IntroduceVariable;) to add an intermediate step for the method call. Also, try moving
the `Objects.requireNonNull()` to the top as its own statement.

No changes have been made to the rules _after_ a super call. It has always been legal to call
instance methods or reference `this`; however, this carries the risk of letting `this` "escape",
i.e., handing over an object to the outside world while it is being constructed. To warn you
about this, a new `javac` linting key, `this-escape`, has been added. You may enable linting by
providing the `-Xlint` option to `javac`. If you only want to enable this single key, use
`-Xlint:this-escape`; to activate all linting rules, add `-Xlint:all`. The warning only deals with
subclass escapes, since these bear the risk of code outside your control doing something shady.