The [Collection](psi_element://java.util.Collection) interface contains a wide variety of
classes that, as per its JavaDoc, contain "a group of objects". Some of these collections organize
their elements in a _sequence_: A [List](psi_element://java.util.List) contains elements in
insertion order, and a [TreeSet](psi_element://java.util.TreeSet) sorts elements according to their
natural ordering or some comparator.

Java 21 introduced the explicit [SequencedCollection](psi_element://java.util.SequencedCollection)
interface for these classes, as well as [SequencedSet](psi_element://java.util.SequencedSet) and
[SequencedMap](psi_element://java.util.SequencedMap). You can see the collection hierarchy with
select example implementations for each group below. Note that `Map` isn't a `Collection` (and never
was).

![](hierarchy.svg)

`reversed()` returns a _view_ of the elements of the underlying collection. If you are unfamiliar
with views: they act like a live projection. Any change in the original collection will affect the
view. Some views even allow to manipulate the original collection through its operations.

As with other methods in `Collection`, some of these methods can throw
`UnsupportedOperationException` at runtime. A `TreeSet` for example sorts its elements, so there is
no way to support `addFirst()` – after all, the inserted element may not be the first in sort order.

Having interface methods throw at runtime may seem contradictionary, as an interface is a contract
of operations a class must support.
However, it is preferable to having multiple interfaces (like `MutableCollection`), since you
cannot specify a Java type declaration like `MutableCollection & SequencedCollection` (outside of
generics). In general, you should treat any collection returned by someone else as immutable, and
make a copy if mutation is required.