Similar how names from multiple package wildcard imports can clash, symbols from different Java
modules can be the same, creating ambiguity. In the example, it's unclear whether we want to
use [java.util.List](psi_element://java.util.List) from module `java.base`,
or [java.awt.List](psi_element://java.awt.List) from `java.desktop`.

The issue can be resolved by adding an explicit import of the desired type; these always have
precedence over module/wildcard imports.

Note that there can also be ambiguity within the same module; so unlike a single wildcard import, a
single module import can lead to ambiguity. For example, a class `Foo` could be inside packages
`org.example.a` and `org.example.b`, both exported by a module `org.example`.

## Should you use module imports?

Many organizations disallow wildcard package imports in their code style guidelines. There are two
main reasons for this:

1. Explicit imports are easier to review for classes imported from the wrong dependency. For
   example, you may have imported a `StringUtils` class from some transitive dependency instead of
   the one from Apache Commons Lang. These accidents can be reduced by using the module system,
   where you are explicit about your dependencies.
2. Code may no longer compile after upgrading a dependency because it introduces a name that already
   exists in another wildcard import in the same file.

However, I'd argue that a **single `import module java.base;`** is fine, and should be the default
style in modern Java code.

1. A large portion of your classes will use some form of collection. Importing `java.base` keeps
   your imports clean.
2. Since it is the only module/wildcard import, there can't be any clashes between multiple such
   imports when upgrading to a more recent version of Java.
3. Classes from the same package _always_ have precedence over these imports, meaning a class
   introduced later to `java.base` will not clash with such an implicit usage of a type. Likewise,
   your existing explicit imports will always win.
4. The JDK team is aware of module imports, so it is unlikely that they will ever add a type name
   that already exists in `java.base`, making intra-module name clashes unlikely.