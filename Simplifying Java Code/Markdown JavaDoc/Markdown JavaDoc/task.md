With [JEP 467: Markdown Documentation Comments](https://openjdk.org/jeps/467) it is now possible to
write JavaDoc comments in Markdown format, instead of the existing mix of custom formatting and
HTML. This helps you write documentation more easily, and it's also simpler to read when not
rendered. Markdown JavaDoc are marked by triple forward slashes `///` instead of `/** */`.
JavaDoc tags like `{@value }` are supported.

See the code for examples. Toggle the rendering using the icon in the gutter to see how it looks
like. 