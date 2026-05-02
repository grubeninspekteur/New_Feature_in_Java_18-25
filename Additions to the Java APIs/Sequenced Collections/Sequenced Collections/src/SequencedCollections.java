import module java.base;

import java.util.Map.Entry;

public class SequencedCollections {

  void main() {
    IO.println("--- sequenced collection ---");
    SequencedCollection<String> listOfStrings = List.of("a", "b", "c");
    IO.println("First: " + listOfStrings.getFirst());
    IO.println("Last: " + listOfStrings.getLast());

    SequencedCollection<String> mutableCopy = new ArrayList<>(listOfStrings);

    var reversed = mutableCopy.reversed();

    // reversed() returns a view, not a copy, meaning it reflects changes of the underlying collection
    mutableCopy.addFirst("0");

    IO.println("copy: " + mutableCopy);
    IO.println("copy reversed: " + reversed);
    IO.println("copy still has the same order: " + mutableCopy);

    IO.println("\n--- sequenced sets ---");
    // TreeSet saves elements in their natural order
    SequencedSet<String> aSet = new TreeSet<>();
    aSet.add("c");
    aSet.add("a");
    aSet.add("b");
    aSet.add("c");
    IO.println("sequenced tree set: " + aSet); // a, b, c

    try {
      // like other operations in Collection, some are only supported on some concrete types
      aSet.addFirst("not allowed");
    } catch (UnsupportedOperationException e) {
      IO.println("This exception was expected: " + e);
    }

    IO.println("\n--- sequenced maps ---");
    SequencedMap<String, String> aMap = new LinkedHashMap<>();
    aMap.put("hello", "world");
    aMap.put("foo", "bar");
    aMap.putFirst("first", "entry");

    IO.println("sequenced map: " + aMap);
    IO.println("last entry: " + aMap.lastEntry());

    // poll removes the entry
    Entry<String, String> firstEntry = aMap.pollFirstEntry();
    IO.println("first entry: " + firstEntry);
    IO.println("map after removal of first entry: " + aMap);

    SequencedCollection<String> sequencedValues = aMap.sequencedValues();
    sequencedValues.removeLast();
    IO.println("map after removal via sequenced view: " + sequencedValues);
  }
}