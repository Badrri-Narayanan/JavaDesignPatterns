# Gang of Four Design Patterns in Java

A catalogue of the 23 design patterns from *Design Patterns: Elements of Reusable Object-Oriented Software*
(Gamma, Helm, Johnson, Vlissides), each with a small runnable example and unit tests.

All 23 patterns are implemented.

## Running

Requires JDK 17+ and Maven.

```sh
mvn package                                         # compile and run the tests
java -cp target/classes designpatterns.App          # run every demo
java -cp target/classes designpatterns.App memento  # run one (or several) by name
```

Each demo is also a plain `main()` in its pattern's package, so you can run it directly from an IDE.

## Patterns

### Creational

| Pattern | Intent | Example | Demo name |
| --- | --- | --- | --- |
| [Abstract Factory](src/main/java/designpatterns/creational/abstractfactory) | Create families of related objects without naming their concrete classes | Light and dark UI themes that each create a matching button and checkbox | `abstract-factory` |
| [Builder](src/main/java/designpatterns/creational/builder) | Separate building a complex object from its representation | Pizza assembled step by step through a fluent builder that validates the result | `builder` |
| [Factory Method](src/main/java/designpatterns/creational/factorymethod) | Let subclasses decide which class to instantiate | Email, SMS and push notification services that each create their own notifier | `factory-method` |
| [Prototype](src/main/java/designpatterns/creational/prototype) | Create new objects by copying an existing one | Shape registry that hands out deep copies of pre-configured circles and rectangles | `prototype` |
| [Singleton](src/main/java/designpatterns/creational/singleton) | Ensure a class has one instance with a global access point | App-wide configuration using the thread-safe holder idiom | `singleton` |

### Structural

| Pattern | Intent | Example | Demo name |
| --- | --- | --- | --- |
| [Adapter](src/main/java/designpatterns/structural/adapter) | Convert one interface into another that clients expect | Third-party Fahrenheit thermometer adapted to the Celsius sensor interface a climate monitor expects | `adapter` |
| [Bridge](src/main/java/designpatterns/structural/bridge) | Decouple an abstraction from its implementation | Basic and advanced remote controls that work with any device, TV or radio | `bridge` |
| [Composite](src/main/java/designpatterns/structural/composite) | Treat individual objects and groups of them uniformly | File system tree where files and directories share size, count and render operations | `composite` |
| [Decorator](src/main/java/designpatterns/structural/decorator) | Add responsibilities to an object dynamically | Tea and coffee wrapped in milk, sugar, cardamom and extra-shot add-ons that stack price and description | `decorator` |
| [Facade](src/main/java/designpatterns/structural/facade) | Provide one simple interface to a subsystem | One placeOrder() call coordinating inventory, payment and shipping subsystems | `facade` |
| [Flyweight](src/main/java/designpatterns/structural/flyweight) | Share fine-grained objects to save memory | Forest of 10,000 trees sharing a handful of TreeType objects for species, colour and texture | `flyweight` |
| [Proxy](src/main/java/designpatterns/structural/proxy) | Control access to an object through a stand-in | Image gallery whose proxies load each high-resolution image only when it is first displayed | `proxy` |

### Behavioural

| Pattern | Intent | Example | Demo name |
| --- | --- | --- | --- |
| [Chain of Responsibility](src/main/java/designpatterns/behavioural/chainofresponsibility) | Pass a request along a chain until a handler deals with it | Document handlers chosen by file extension | `chain-of-responsibility` |
| [Command](src/main/java/designpatterns/behavioural/command) | Wrap a request in an object so it can be queued, logged or undone | Toolbar buttons that edit a document, with undo history | `command` |
| [Interpreter](src/main/java/designpatterns/behavioural/interpreter) | Represent a grammar as objects and evaluate sentences in it | Arithmetic expression tree with a postfix parser | `interpreter` |
| [Iterator](src/main/java/designpatterns/behavioural/iterator) | Traverse a collection without exposing its internals | Iterator over a hand-written linked list | `iterator` |
| [Mediator](src/main/java/designpatterns/behavioural/mediator) | Centralise how a set of objects interact | Button, fan and power supply coordinated by a mediator | `mediator` |
| [Memento](src/main/java/designpatterns/behavioural/memento) | Capture and restore an object's state without breaking encapsulation | Text editor with undo | `memento` |
| [Observer](src/main/java/designpatterns/behavioural/observer) | Notify dependents automatically when an object changes | Passengers watching a suburban train; teams watching a website's status | `observer-train`, `observer-website` |
| [State](src/main/java/designpatterns/behavioural/state) | Change an object's behaviour when its internal state changes | Parcel moving from ordered to shipped to delivered | `state` |
| [Strategy](src/main/java/designpatterns/behavioural/strategy) | Make a family of algorithms interchangeable | Swappable arithmetic operations | `strategy` |
| [Template Method](src/main/java/designpatterns/behavioural/templatemethod) | Fix an algorithm's skeleton and let subclasses fill in steps | Starting a car versus a bicycle | `template-method` |
| [Visitor](src/main/java/designpatterns/behavioural/visitor) | Add operations to a class hierarchy without changing it | Display visitor over computer parts | `visitor` |
