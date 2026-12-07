# Java

- What is Java?
    - Java is a Programming Language
    - Created in ~1990s
    - Platform independent, thanks to JVM arch
    - Compile a file to ByteCode (.calss) using `javac`, and run it using `java file.calss`
    - IDE I will be using - IntelliJ IDEA, just because I am familiar with Android Studio

## Hello World

```java
package com.jaswanthsngp;

class Main {
    public static void main() {
        // to print
        System.out.println("Hello World! Enter Your Name");

        // to read
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println("Hi " + name);
    }
}
```

## Data Types

### Primitive / Basic Types

- Basic structures for data
- Memory and Operators managed by Java
- Variable points to Memory Block that stores values

List of Basic Types, and some metadata

- int
    - 4 Bytes => 32 bits
    - `Integer.MIN_VALUE = -2147483648`
    - `Integer.MAX_VALUE = 2147483647`
    - Other variations
        - byte - 1 Byte
        - short - 2 Bytes
        - long - 8 Bytes
- double
    - For floating point integers
    - Takes 8 Bytes
    - `Double.MIN_VALUE = 4.9E-324`
    - `Double.MAX_VALUE = 1.7976931348623157E308`
    - Smaller variaition - `float`
        - 4 Bytes
        - Supports from `1.4E-45` to `3.4028235E38`
- char
    - Used to represent characters
    - 2 Byte => 256 characters
    - Follows ASCII format
- boolean
    - 1 bit
    - true / false

```java
package com.jaswanthsngp;

class Main {
    public static void main() {
        byte age = 21;
        short year = 2026;
        int iceAge = -12000;
        long earthAge = 4_540_000_000L;
        float pi = 3.14F;
        double avagadroNumber = 6.023E23;
        char a = 'a';
        boolean gotIt = true;
    }
}
```

### Structural / Reference Types

- Organized Structures that employ primitive types to store data
- Implemented as classes inside Java, and initialized as objects when using
- Points to to a memory block that points to value location (or referencing it)
- So when assigned to each other, you're passing a pointer, not a value


#### Strings

- From `java.lang` package (auto-imported)
- Immutable, any modification results in a new string
- `+` means concatenation
- Some useful built-in methods
    - startsWith(String x) -> boolean
    - endsWith(String x) -> boolean
    - trim() -> boolean
    - length() -> int
    - indexOf(String x) -> int
    - indexOf(char c) -> int
    - replace(String target, String replacement) -> String
    - toUpperCase() -> String
    - toLowerCase() -> String
    - trim() -> String
    - subString(int start, int end) -> String
    - matches("*regex.") -> boolean
    - equals(string s) -> boolean
    - equalsIgnoreCase(string s) -> boolean
    - compareTo(string s) -> int

```java
package com.jaswanthsngp;

class Main {
    public static void main() {
        String message = "Hello World!!";
        // in backend, it is converted to message = new String("Hello World!!");
    }
}
```

##### Regular Expressions

- Java Regex is maintained by following two classes
    - java.util.regex.Pattern
    - java.util.regex.Matcher
- Pattern is used to Compile regex from a String, and do basic matching (returns boolean)
- Matcher takes Pattern as an input, and has capability to do advanced opertions (iterations on matches, etc.)
- Syntax
    - `.` is wildcard
    - `*` means any number of chracters, and not a wildcard (like in Python / JS)
    - `.*` is universal wildcard
    - `^` matches only start of string
    - `$` matches only end of string
    - `[]` matches any character inside square brackets
    - `()` matches substring bounded by parantheses
    - `-` is used to denote range, like `[a-z]`
    - `\` is the escape character
    - Class Codes
        - `\\d` for Digits
        - `\\D` for non-digits
        - `\\w` for words (`[a-zA-z_0-9]`)
        - `\\W` for non-words
        - `\\s` for spaces, tabs, and newlines
        - `\\h` for only spaces and tabs
    - Quantifier
        - `*` matches 0 or more matches
        - `+` matches 1 or more matches
        - `{n}` matches n matches
        - `{n-m}` matches n to m matches
- Examples
```java

String text = "This is a sample string where regex searches for is";
String regex = "is";

// simplest
boolean hasIs = Pattern.matches(regex, text);

// advanced
Pattern pattern = Pattern.compile(regex);
Matcher matcher = pattern.matcher(text);

while(matcher.find()){
    System.out.println("Found match at: "  + matcher.start() + " to " + matcher.end());
}
```

- String class also has some inbuilt methods for regex matching. Those are
    - matches(regex) -> boolean
    - split(regex) -> String[]
    - replaceFirst(regex, replacement) -> string
    - replaceAll(regex, replacement) -> string

#### Arrays

- Length is fixed
- Internal items can be modified, but not arrays 
```java
package com.jaswanthsngp;

import java.util.Arrays;

class Main {
    public static void main() {
        // An integer arrray of size 5
        int[] array = new int[5];
        // by default, all items are 0
        array[2] = 3;

        // another way to initialize
        int[] numbers = {2, 3, 4, 6, 1}
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));

        int[][] matrix = new int[2][3];
        matrix[1][2] = 3;
        System.out.println(Arrays.deepToString(matrix));
    }
}
```

### Collections

#### ArrayList

- More list C++ vector
- Sub Class of `List` class, along with LinkedList, Vector, and Stack
- Iterable + Random Access
- Adding to an ArrayList -> `arrayList.add(object)`
- Item at and index can be accessed through expressions - `arrayList.getIndex(0)`
- To remove -> `arrayList.remove(0)`
- Usually type-insensitive, but a type can be bounded by initiating as `ArrayList<ClassName>`
- LinkedList and Vector have similar methods, but ArrayList is faster
    - LinkedList doesn't have random acccess, and is used rarely
    - Vector has only synchronous methods, which usually make it better when using multithreading.
        But, we don't use it because ArrayList can also be used there


#### Sets

- No duplicate elements
- 4 Types
    - HashSet
        - Most common / most used
        - Elements are unordered
        - Backed by a HashMap 
    - LinkedHashSet
        - HashSet + Ordered by insertion
        - Adding an element again doesn't modify order
    - TreeSet
        - Ordered by value
        - Ordering can be modified by using a Comparator
    - EnumSet
        - Set, but for enums only
    - Plus one more type for Concurrency
- Methods 
    - add(object)
    - contains(object)
    - remove(object)
    - addAll(set)
    - removeAll(set)
    - retainAll(set)
    - size()
    - isEmpty()
    - clear()

#### Maps

- Key, value pairs + no duplicate keys
- x Types
    - HashMap
    - HashTable
    - EnumMap
    - IdentityHashMap
    - LinkedHashMap
    - Properties
    - TreeMap
    - WeakHashMap
- Methods
    - put(key, value)
    - get(key)
    - putAll(map)
    - getOrDefault(key, defaultValue)
    - containsKey(key)
    - containsValue(value)
    - remove(key)
    - clear()
    - replace(key, value)
        - updates only if the keys is exiting
    - compute(key, lambda(key, value))
        - Applies lambda on key, value pair and updates the value
    - computeIfAbsent(key, lambda(key))
        - Adds return value of lambda for key, if key is absent
    - computeIfPresent(key, lambda(key, value))
        - compute, but doesn't execute if key is absent / if value is null
    - merge(key, defaultValue, lambda(oldValue, newValue))
        - compute, but safer
        - when a null is encountered, defaultValue is added
        - when a non-null is encountered, return value of lambda is added

#### Queue

- Queue is an interface, implemented by both LinkedList and PriorityQueue
- So, to crete a Queue, we have two methods
    - `Queue llq = new LinkedList()`
        - This is the generic Queue implementation
    - `Queue pq = new PriorityQueue()`
        - This is for weight based queuing
- Methods are two types. One throws exception, and the other don't
    - Throws exception
        - add(object)   // add
        - remove()      // remove
        - element()     // see
    - Doesn't throw exception
        - offer(object) // add
        - poll()        // remove
        - peek()        // see
    - Doesn't matter
        - clear()
        - size()
        - contains()

#### Deque

- Deque is also an interface, implemented by both LinkedList and ArrayDeque
- ArrayDeque is preferred, due to performance
- Methods
    - add(object)       // adds to tail
    - addFirst(object)
    - addLast(object)
    - offer(object)     // adds to tail
    - offerFirst(object)
    - offerLast(object)
    - push(object)      // adds to head, throws exception
    - remove()          // removes from head
    - removeFirst()
    - removeLast()
    - poll()            // removes from head
    - pollFirst()
    - pollLast()
    - pop()             // removes from head
    - peek()            // shows head
    - peekFirst()
    - peekLast()
    - getFirst()        // throws exception
    - getLast()
    - contains()
    - size()
    - clear()

#### Stack

- Stack class has 3 basic operations, and is Searchable
    - push(object)
    - pop()
    - peek()
    - search()
    - size()

#### Iterators & Iterables

- All the above datatypes are Iterables, i.e. can be iterated
- Iterators can be initiated with `iterable.iterator()` method, and can be traversed using a loop
- Notable methods
    - hasNext(), next()
    - hasPrevious(), previous()
    - remove()
    - forEachRemaining(lambda) / forEach(lambda)

#### DateTime

- Handled in `java.time` module, and all classes create immutable objects

##### LocalDateTime
- `java.time.LocalDateTime` is most used to represent DateTime, and acts independent of timezone
- Methods
    - now() -> LocalDateTime
    - of(year, month, date, hour, minute) -> LocalDateTime
    - parse("2015-02-20T06:30:00") -> LocalDateTime
    - plus(), plusDays(), plusHours(), etc.
    - minus(), minusDays(), minusHours(), etc.
    - format(DateTimeFormatter) -> String
    - format(DateTimeFormatter).withLocale(Locale) -> String

##### ZonedDateTime
- Can have TimeZone data, in addition to LocalDateTime
- Example
```java
ZoneId zoneId = ZoneId.of("Europe/Paris");
ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, zoneId);
```

##### OffsetDateTime
- LocalDateTime + a time zone offset
```java
ZoneOffset offset = ZoneOffset.of("+02:00");

OffsetDateTime offSetByTwo = OffsetDateTime
  .of(localDateTime, offset);
```

##### Period & Duration

- Both of these can be used as values in `plus()` and `minus()` methods of LocalDate and LocalTime
respectiely, and LocalDateTime can be used with both, and to get differences between several dates
- Period is for days, weeks, months and years; and Duration is for hours, minutes, seconds, etc.
```java
LocalDateTime initialDateTime = LocalDateTime.now();
LocalDateTime finalDateTime = initalDateTime.plus(Period.ofDays(5)).plus(Duration.ofSeconds(30));
```


## Variables

- Specify type - `int`, `double`, `boolean`, `String`
- Add `final` before type to make it immutable
- Add `static` before that to load it only once
    - Useful to maintain a single state for multiple Instances of a class
    - Example: `static final Point origin = new Point(0, 0);`

## Operators

### Binary / Unary

- `+` to add
- `-` to subtract
- `*` to multiply
- `/` to divide
- `%` for modulus
- `++` to increment => prefix `++x` and postfix `x++` are suppported
- `--` to decrement => prefix `--x` and postfix `x--` are suppported
- Compound any binary operators to create Augmented Operators: `+=`, `-=`, `*=`, `/=` and `%=`
- Two different types can't be used together, without casting
- Implicit conversions are supported, for compatible groups
    - Numbers go in this order `byte > short > int > long > float > double`
- Example `double x;` to int => `(int)x`
- Wrapper classes can also be used for casting => `Float.parseFloat("3.14")`
- `java.lang.Math` is can be used to perform some other operations
    - round(float / double) -> double
    - ceul(float / double) -> double
    - floor(float / double) -> double
    - max(<T>, <T>) -> <T>
    - min(<T>, <T>) -> <T>
    - random() -> double from 0.0 to 1.0

### Comparison / Logical

- `==`. `!=`, `>`, `<`, `<=`, `>=`
- `&&` -> and
- `||` -> or
- `!` -> not

## Control Statements

### Conditionsals

```java

// if - else
if(var1 > var2 && cond1) {
    // do something
} else if (cond1) {
    // do something else
} else {
    // do something
}

// ternary operator
String var3 = cond1 ? "Good" : "Bad";

// Switch Case 
switch (role) {
    case "admin":
        System.out.println("Let us get to the issue list");
        break;
    case "contribute":
        System.out.println("Here is the issue assigned to you");
        break;
    default:
        System.out.println("Got an issue? Raise it here");
}

```

### Loops

#### For Loop
```java
for(int i=0; i<n; i++) {
    System.out.println("Hello World!");
}

for(int i: myArray) {
    System.out.println(i);
}
```

#### While
```java
int i = 5;
while(i>0) {
    System.out.println("Hello World!");
    i--;
}
```

#### Do-While

```java
int i=-1;
do {
    System.out.println("Hello World!");
    i--;
} while (i > 0);
```


## Classes, Interfaces and Inheritance

### Classes

- A Class is a custom data type which can be defined as a combination of 
    fields, methods, and other classes
Eg.

```java
package com.jaswanthsngp;

public class Car {
    // variables inside a class are called fields
    public string brand = null;
    public string model = null;
    public string color = null;

    // static fields are stored across objects
    private static carsSold = 0;

    // default constructor
    public Car() {

    }

    // overloaded / custom constructor
    public Car(string theBrand, string theModel, string theColor) {
        // fields are best accessed when using this. operator
        this.brand = theBrand;
        this.model = theModel;
        this.color = theColor;
    }

    // methods (aka functions outside java) are used for some operations
    public void setColor(string newColor) {
        this.color = newColor;
    }

    // inner classes (aka nested classes outside java) are used for metadata
    public class Engine {
        public int volume = 0; // in cc
        public int horsePower = 0; // in hp
    }

    /* 
    Fields / methods / inner classes have these access lables
        - public -> accessible from anywhere
        - private -> accessible only from inside the class
        - protected -> this class and its children
        - default / none specified -> anywhere inside package
    */
}
```

### Class Inheritance

- Java supports only Single (A -> B), Hierarchial (A -> B, A -> C), and Multi-Level (A -> B -> C) inheritance. Multiple (A -> C, B -> C) inheritance is left out by design for classes

Eg.

```java
package com.jaswanthsngp;

public class Vehicle {
    public Vehicle() {
        
    }

    public bool startVehicle() {

    }

    public string getMetaData() {

    }
}

public class Car extends Vehicle {
    public Car() {
        // initialize parent classs in constructor
        super();
    }

    @Override
    public string getMetaData() {
        // to override a method, we must use @Override annotation
    }
}

public class Bike extends Vehicle {
    public Bike() {
        super()
    }

    public int getSpeed() {
        // custom child-only methods can also be defined, which 
        // do not interfere with parent class methods
    }
}

```

### Interfaces

- Interfaces contain fields, abstract methods (without definition) and static / default methods
- Any non-abstract class inheriting the interface must implement all the non-static / non-default methods
- static methods -> called by using interface name
- default methods -> any non-static & non-abstract methods in interface. Child class doesn't need to implement these
- abstract methods -> empty method definitions -> must be implemented by child classes
- Following types can implement an interface
    - Java Class
    - Java Abstract Class
    - Java Nested Class
    - Java Enum
    - Java Dynamic Proxy
- An Interface can inherit other interfaces. Single, Hierarchial, Multi Level, and Multiple inheritances are allowed from interface to interface
- Interfaces are best used to implement multiple inheritance structures & abstraction in java.

Example Implementation:

```java

public interface testInterface {
    // by default, all the fields are static final by default
    int somefield = 32;

    // any methods without static / default keyword are abstract by default
    public void getSomeField();

    public default void someDefaultMethod() {
        doSomeThing();
    }

    public static void someStaticMethod() {
        doSomeThing();
    }
}

public class testClass implements testInterface {
    @Override
    public void getSomeField() {
        // do something
    }
}
```

### Abstract Classes

Abstract classes are more like a combination of both class and an interface. With these

- You can define a default template of a class, by implementing an interface
- You can extend this abstract class to form new classes, maintaining structural hierarchy

Example Implementation, with Interface and a child class
```java

// interface definition
public interface URLProcessor {
    public void process(URL url) throws IOException;
}

// abstract class implemented from interface, making sure 
// 'process' method will be same across child classes
public abstract class URLProcessorBase implements URLProcessor {

    public void process(URL url) throws IOException {
        URLConnection urlConnection = url.openConnection();
        InputStream input = urlConnection.getInputStream();

        try{
            processURLData(input);
        } finally {
            input.close();
        }
    }

    protected abstract void processURLData(InputStream input)
        throws IOException;

}

// Sub class impleemntation
public class URLProcessorImpl extends URLProcessorBase {

    @Override
    protected void processURLData(InputStream input) throws IOException {
        int data = input.read();
        while(data != -1){
            System.out.println((char) data);
            data = input.read();
        }
    }
}

// main
URLProcessor urlProcessor = new URLProcessorImpl();
urlProcessor.process(new URL("http://example.com"));


// here, we see user instantiating a new object of subclass

// if he needs a custom definition for this one use case, abstract class helps him
// create an inline object, making the implementation more flexible

URLProcessor customOneTimer = new URLProcessorBase {
    @Override
    protected void processURLData(InputStream input) throws IOException { 
        System.out.println("Some custom processing for " + input.read());
    }
}
```

### Enums

- A collection of static values that can be used as variables

Basic Example:
```java
public enum Level {
    LOW, MEDIUM, HIGH;
}
```

Advanced Example:
```java
public enum Level {
    LOW {
        @Override
        public string metadata() {
            return LOW + this.value;
        }
    },
    MEDIUM(1) {
        @Override
        public string metadata() {
            return MEDIUM + this.value;
        }
    },
    HIGH(2) {
        @Override
        public string metadata() {
            return HIGH + this.value;
        }
    };

    // enums can contain fields, and custom constructors
    public value = 0;
    Level(int val) {
        this.value = val;
    }

    // abstract methods can be defined too, and must be implemented 
    // as objects, since inheritance doesn't work for Enums
    public abstract string metadata();
}
```

### Record

- A special type of class, that contains only static final values.
- Record once created cannot be modified
- Methods can be defined in an enum, to do some processing

Example:
```java
public record Vehicle(String brand, String licensePlate) {
    // fields are defined as params, no constructor needed

    // a custom method to implement processing
    public String brandAsLowerCase() {
        return brand().toLowerCase();
    }
    // static methods can be used here too
    public static String brandAsUpperCase(Vehicle vehicle) {
        return vehicle.brand.toUpperCase();
    }
}
```

## Exception Handling

- Exceptions are thrown when program behaves unexpectely, due to invalid inputs, or intermittent issues (like db or file cursor faiures, etc)
- Java handles all the exceptions by defualt, and the designed behaviour here is to terminate the program, with an exception stack trace
- But, this is not very favourable in many cases, like long runnig jobs, or a 24/7 on server, etc.
- Best solution here is to use try..catch..finally behaviour to catch and handle the exceptions in our way
- Here is an example exception handling

```java
class Example {
    public static void main() {
        // exception can be handled via try..catch..finally block
        try {
            // you try something
            someMethod();
            return;
        } catch(ArithmenicException ae) {
            // use specific exception type for what you kow could go wrong
            System.out.println("Invalid Mathematical operation");
        } catch(Exception e) {
            // default catch statement for other unexpected errors
            System.out.prinln("Some error occured");
        } finally {
            // gets executed no matter what
            System.out.println("Exited main");

            // even if the return is executed in try / catch
            // and a return here takes precendence over any return in try / catch
            return;
        }
    }

    // or you can just throw the exception, for the parent function to handle
    // it ideal to have exception handling only on top level (main), 
    // and throw any exceptions from below
    private static void someMethod() throws ArithmeticException {
        return 20 / 0;
    }
}
```

### Custom Exceptions

- Not all the existing excptions are suitable for logging, in a real world business case
- Eg - balance cannot be -ve after a trascaction. we don't have a default exception in java for that
- This is why, it is often customary to create some custom exceptions, so you understand better when debugging

```java

class CustomException extends Exception {
    CustomException() {

    }
    CustomException(String message) {
    // Exception class has such constructor for passing some custom messages
    // would be better to use that constructor for flexible code
        super(message)
    }
    CustomException(Throwable cause) {
    // Throwable is a parent of Exception class, along with Error class
    // giving a cause with this exception allows this exception to be used by other exceptions
        super(cause);
    }
    CustomException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

## Optionals

- This is one way to handle nullable variables in java

```java
@Test
public void test() {
    // initializing with value
    Optional<String> opt = Optinal.of("Some String");
    assertTrue(opt.isPresent());

    // initializing with null / other nullable variable
    opt = ofNullable(null)
    assertTrue(opt.isEmpty());

    // methods can be executed based on the presence
    opt.isPresent(() -> "some other string");

    // or default values could be set using literals or methods
    opt = Optional.ofNullable(null).orElse("default string");
    opt = Optional.ofNullable(null).orElseGet(() -> "default string");


    // another option is to throw an exception (using an exception constructor here)
    opt = Optional.ofNullable(null).orElseThrow(IllegalArgumentException::new);
    // by default, this thorws NoSuchElementException
    opt = Optional.ofNullable(null).orElseThrow();

    // finally, you can use the vaule with .get(),
    String val = opt.get();

    // transoform with .map()
    List<String> companies = {"apple", "google", "microsoft"};
    Optional<List<String>> lstOpt = Optional.of(companies);
    List<Integer> companySizes = lstOpt.map(x -> x.size());

    // and filter with or without list (searching for a string of size > 20 here)
    boolean hasBigCompany = lstOpt.filter(x -> x > 20).isPresent();
}
```

## IO Operations

### Through Terminal

```java
import java.util.Scanner;

public static void main() {
    int x = 0;

    // Scanner is a utilit object to read from input streams
    Scanner sc = new Scanner(System.in);
    // here, System.in is the default input stream, which is terminal

    x = sc.nextInt();

    String s = "";
    s = sc.nextLine();

    // output is sout, as we already know
    System.out.println(s);

    sc.close();
}
```

Here are the methods to read from any Stream, without Scanner Object, using System.in as reference
```java
public static void main() {
    int data = System.in.read();
    // read() returns 1 byte

    byte[] b;
    System.in.read(b);
    // reads into bytes array

    int offset = 10, len = 15;
    System.in.read(b, offset, len);
    // reads into bytes array, with an offset and a length

    int bytesLeft = System.in.available();
    // available() gives how many readable bytes are left in the stream

    System.in.close();
    // and you can cloe the connection once done

    // anyway, scanner is recommended for cleaner code
}
```

## Concurrency

- Java used to follow **Shared State Concurrency Model**, until Java 5, which assumed that 
    the threads share objects
- In the later version, it switched to **Shared Nothing** or **Separate State** concurrency model, 
    which assumes that the threads do not share objects / data. But communication between different 
    levels of workers is done through channels

### Threads

- Thread takes in an object of a class, that defines a `public void run()` method, and also
    - Either extends Thread class
    - Or implements Runnable interface
- You could also use an anonymous class to do so. Examples include

```java
public class ThreadBasedClass extends Thread {
    public void run() {
        System.out.println("Hello, inside a Thread");
    }
}

public class RunnableBasedClass implements Runnable {
    public void run() {
        System.out.println("Hello, inside a Thread");
    }
}

public class Main() {
    public static void main() {
        // Defining Runnable based implementations
        Runnable intefaceBasedRunnable = new RunnableBasedClass();
        Runnable anonymousRunnable = new Runnable() {
            public void run() {
                System.out.println("Hello, inside a Thread");
            }
        };
        Runnable lambdaRunnable = () -> {
            System.out.println("Hello, inside a Thread");
        };

        // Initializing Threads for Runnables
        Thread runnableInterfaceThread = new Thread(interfaceBasedRunnable);
        Thread anonymousRunnableThread = new Thread(anonymousRunnableThread);
        Thread lambdaRunnableThread = new Thread(lambdaRunnableThread);
        Thread threadWithAName = new Thread(lambdaRunnableThread, "Thread Name")
        
        // Defining & Initializing Thread Implementations
        Thread threadObject = new ThreadBasedClassObject();
        Thread threadAnonymousObject = new Thread("Thread Name") {
            public void run() {
                System.out.println("Hello, inside a Thread");
                
            }
        };

        // any kind of thread, can be started by using .start() method
        threadObject.start();
        lambdaRunnableThread.start();
        threadAnonymousObject.start();

        // Threads are also pausable, using sleep(int timeInMS) method
        Thread exampleTread = new Thread("Some new Thread") {
            public void run() {
                System.out.println(getName() + "is going to sleep for 3 min");
                Thread.sleep(3000);
                System.out.println("Thread " + Thread.currentThread.getName() + " woke up");
            }
        };
    }
}
```
- Every thread starts with a `start()` method, and can be paused with a `sleep()` method
- `stop()` method is deprecated, and we have to implement this one manually to make sure all the 
    objects used by this thread are in a usable state before stopping the thread. Here is an example
```java
public class MyRunnable implements Runnable {
    // flag which says if thread should be running
    private boolean doStop = false;

    // this is intended to be called by another thread, in case this one needs to be terminated
    public synchronized void doStop() {
        this.doStop = true;
    }

    private synchronized boolean keepRunning() {
        return this.doStop == false;
    }

    @Override
    public void run() {
        while(keepRunning()) {
            // keep doing what this thread should do.
            System.out.println("Running");

            try {
                Thread.sleep(3L * 1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }
}

public class MyRunnableMain {

    public static void main(String[] args) {
        MyRunnable myRunnable = new MyRunnable();

        Thread thread = new Thread(myRunnable);

        thread.start();

        try {
            Thread.sleep(10L * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // calling the stop method, from external thread
        myRunnable.doStop();
    }
}
```
- Threads can also act as Daemons (that run independent of JVM), using `.setDaemon(true)` setting
- You can make a thread wait for other by joining both the treads using `.join()` method

### Virtual Threads

- Virtual Threads are introduced in as preview in Java 19, and are permanant from Java 21
- Virtual Threads are switched into and out of Platform Threads, which are linked to a single OS thread
- This kind of switching happens when the vThread starts a blocking operation, like a network call
- This lets the JVM swap other vThread into the platform thread. This works more like virtual memory 
    handled by OS, but these threads are handled only by JVM
- Initializing / Starting a vThread
```java
Runnable runnable = () -> {System.out.println("in vThread")};
// start immediately
Thread vThread = Thread.ofVirtual.start(runnable);
// start later
Thread vThreadStartLater = Thread.ofVirtual.unstarted(runnable);
vThreadStartLater.start();
```

### Volatile Keyword and Synchronization

- Any variable initialized with `volatile` keyword guarantees that
    - Variable is referenced from Main Memory only (without loading into CPU Cache)
    - Variable is written back to Main Memory only
    - Instructions that are to be executed before this variable read / write are never reordered
        to execute after this read / write
    - Instructions that are to be executed after this variable read / write are never reordered 
        to execute before this read / write
- Using volatile keyword is useful in cases only one Thread writes into variable, but many read it.
- This logic regularly fails when used alone, when there are multiple threads writing to variable
- To tackle this problem `syncrhonized` blocks / methods are used, to make read / write actions atomic
```java
public class SynchornizedExample {
    public static synchronized void staticSynchornizedMethod() {
        // only one thread can access this method at any time, 
        // making it atomic at class scope
    }

    public synchronized void synchronizedInstanceMethod() {
        // this method can be accessed by only one thread per instance, making it
        // atomic at this Instance scope
    }

    public static void staticSynchronizedBlock() {
        // some async code
        synchronized(SynchronizedExample.class){
            // This block is atomic in class scope, because we pass Class as scope
            // but anything outside this block, can be executed in parellel by thread
        }
        // some async code
    }

    public void synchromizedInstanceBlock() {
        // some async code
        synchronized(this) {
            // this block is atomic at this object / instace scope
            // so, only one thread per instance can access this block, at any time
        }
        // some async code
    }
}
```
- Sometimes, JVM allocates a shared L2 cache line (a block of cache) to two threads, leading to False Sharing. 
- This never results in inconsistent data, but slows down the program.
- Problem is, when an L2 cache line is updated, corresponding L1 caches (lower level CPU caches) should also be updated.
- Since this is shared between 2 threads, update by thread A forces thread B to refresh its corresponding data, although it is up to date.
- To avoid this slow down, `@Contended` annotation is used, for any fields that we think should have a
    dedicated cache line

### Thread Communication

- Most basic form of Thread communication is through `wait()` and `notify()` methods of Object class
- When `wait()` is called, thread waits for some other thread to release the lock of the object
- When `notify()` or `notifyAll()` are called, it the thread holding object will release it. `notify()` and
    `notifyAll()` can be called by only the thread using object.
- But we need to take care of many low-level aspects when using these two, so we never use it
- Alternatives are, **Locks**, **Semaphores**, **Blocking Queues**, and **Thread Pools**.
- And, `wait()` is not consistent. JVM allows **Spurious Wakeup** of a thread, where it randomly 
    comes out of `wait()` without any other thread calling `notify()`. This results in bugs, since 
    two threads will be operating on an object at same time

### Locks

- Library path - `java.util.concurrent.locks.Lock`
- Locks are managed by a standalone `Lock` object, unlike `wait()` and `notify()` which operate on 
    the shared object
- We acquire lock using `lock()` method before taking over a shared object, and release it using `unlock()`
    method
```java
Lock lock = new Lock();
lock.lock();
try{
  //do critical section code, which may throw exception
} finally {
  lock.unlock();
}
```
- ReadWriteLock is another implementation of Lock, where the lock can be obtained either for 
    reading, or writing
- Rules that ReadWriteLocks follows are
    - On ReadLock request, provide it only after WriteLock is released
    - On WriteLock request, provide it only after all the ReadLocks and WriteLocks are released
    - When a ReadLock is acquired, other ReadLocks can be granted
    - When a WriteLock is acquired, no other ReadWrite Locks can be granted
- Above two implementations create an inconsitent state, if `lock()` is called twice by the same thread
    without calling `unlock()` in between
- ReentrantLock and ReentrantReadWriteLocks are the other variants, where same thread can lock upto 
    Integer.MAX_VALUE times, without having to unlock.

### Semaphores

- Locks have a limitation - Only one thread can access a resource at a time
- Semaphores are used to limit the number of threads accessing a resource, upto Integer.MAX_VALUE
- But, writing to a shared object in a semaphore is safe. So, real-world applications include
    rate-limiting scenarios like Shared Database Pool, Shared API Pool, etc.
- A Semaphore can be `acquired()`d and `release()`d.

### Blocking Queue

- Blocking Queue is a specialezed data structure for Concurrency, which is used as a channel between
    multiple levels of threads, in an event driven architecture (like a ServiceBus in Azure)
- Methods
    - Waiting operations
        - put(element)
        - take()
    - Polling operations (try and return false if not possible)
        - offer(element)
        - poll() // returns and pops tail
        - peek() // returns head
    - Error-Throwing operations
        - add(element)
        - remove()

### Thread Pools

- A Thread pool contains a fixed number of Threads, that are used to run tasks assigned to the Pool
- Having fixed number of Threads eliminates the overhead of creating and closing individual threads
- Generally, it is implemented as a BlockingQueue of tasks, from where the internal threads
    take tasks, whenever the threads are free.
- `ExecutorService` is the default interface, used for implementation of a Thread Pool in Java. It is
    implemented by
    - ThreadPoolExecutor
    - ScheduledThreadPoolExecutor
- ExecutorServices are created using factory methods
    - Executors.newSingleThreadExecutor()
    - Executors.newFixedThreadPool(10)
    - Executors.newScheduledThreadPool(10)
    - Executors.newVirtualThreadPerTaskExecutor()
- To run tasks using an executor, we can use one of the following
    - execute(Runnable) -> void
        - Doesn't return any value, but just submits the task and tracks till completion / failure
        - Debugging is hard, because even exceptions are not caught
    - submit(Runnable) -> Future
        - Returns a Future, indicating the exception raised by Runnable. null return means success
        - Runnables don't return a value, so the Future is only used for exception handling
    - submit(Callable) -> Future
        - Returns a Future object, with value returned by callable and any exception thrown
        - Future.get() method can be used to get the return value, and process later
    - invokeAny(Set<Callable>) -> Future
        - Waits for completion / failure of any one task, and returns futures for that
    - invokeAll(Set<Callable>) -> Set<Future>
        - Waits for completion / failure of all the tasks, and returns futures for those
- Finally, executorService can be termniated through
    - shutdown()
        - Waits for all the tasks to finish, then exits
        - But this also occurs in a new thread, so main thread doesn't wait
    - shutDownNow()
        - Forces current tasks to finish, and exits
        - But this also occurs in a new thread, so main thread doesn't wait
    - awaitTermination(int waitTime, TimeUnit timeUnit)
        - Blocks the main thread until service has shut down, or waitTime is over
        - Generally not needed, since shutdown is called in finally block by best pratice
- Some code samples
```java
public static void sampleTask() {
    long time = (long)(Math.random() * 10000);
    System.out.println("Starting " + Thread.currentThread().getName() + " which runs for " + time / 1000.0 + "s");
    try {
        Thread.sleep(time);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
    System.out.println(Thread.currentThread().getName() + " completed execution");
}

// .execute()
public static void excecutorServiceExecuteRunnables() {
    ExecutorService executorService = Executors.newFixedThreadPool(10);
    Runnable runnable = () -> {
        sampleTask();
        System.out.println(Thread.currentThread().getName() + " completed execution");
    };

    try {
        for(int i=0; i<20; i++) {
            executorService.execute(runnable);
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        executorService.shutdown();
    }
}

// .submit(Runnable)
public static void excecutorServiceSubmitRunnables() {
    ExecutorService executorService = Executors.newFixedThreadPool(10);
    ArrayList<Future> futures = new ArrayList<>();
    Runnable runnable = () -> {
        sampleTask();
    };

    try {
        for(int i=0; i<20; i++) {
            Future future = executorService.submit(runnable);
            futures.add(future);
        }

        for(Future future: futures) {
            if(future.get() != null) {
                System.out.println(future.get());
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        executorService.shutdown();
    }
}

// .submit(Callable)
public static void excecutorServiceSubmitCallables() {
    ExecutorService executorService = Executors.newFixedThreadPool(10);
    ArrayList<Future> futures = new ArrayList<>();

    Callable callable = () -> {
        sampleTask();
        return Thread.currentThread().getName();
    };

    try {
        for(int i=0; i<20; i++) {
            Future future = executorService.submit(callable);
            futures.add(future);
        }

        for(Future future: futures) {
            System.out.println(future.get());
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        executorService.shutdown();
    }
}
```

### Non Blocking Concurrency

- All the algorithms and data structures discussed above are used for Blocking Concurrency, i.e.
    the thread waits until the lock is granted.
- In non-blocking algorithms, threads never enter the wating state, and are never prone to deadlocks
- This will be extremely useful for I/O intensive applications (such as writing to files / network calls),
    where each I/O reuquest is separate, and there would be no shared resources to manipulate
- This is also applicable to DB queries, because DB guarantees inconsistent state is not generated, 
    if any two queries targetting same resource are executed concurrently.
- But for CPU intensive tasks, it is easier to have blocking algorithms, since it makes handling
    objects and threads easier.

### CompletableFutures

- CompletableFuture is the non-blocking implementation similar to ExecutorService & Future, 
    introduced in Java 8.
- This implements `CompletableStage` and `Future` interfaces, and has additional features like 
    method chaining, rich exception handling apis, etc.
- Some of the main methods
    - runAsync(() -> {})
    - supplyAsync(() -> {return something;})
    - thenApply((result) -> result + "transform")
    - thenAccept((result) -> {})
    - thenRun(() -> {})
    - thenCompose((result) -> {return newCompletableFuture})
    - thenCombine(anotherCompletableFuture, (thisResult, thatResult) -> {return result})
    - exceptionally(exception -> {/*do smoething with exception*/})
    - whenComplete((result, exception) -> {/*do smoething with exception*/})
    - handle((result, exception) -> {/*do smoething with exception*/ return something;})
    - join() / get() // main thread gets blocked on this call, don't use unless necesssary
    - allOf(future1, future2, future3, ...) // main thread gets blocked on this call, don't use unless necesssary
    - anyOf(future1, future2, future3, ...) // main thread gets blocked on this call, don't use unless necesssary
- Sample Code
```java
public static void sampleTask() {
    long time = (long)(Math.random() * 10000);
    System.out.println("Starting " + Thread.currentThread().getName() + " which runs for " + time / 1000.0 + "s");
    try {
        Thread.sleep(time);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
    System.out.println(Thread.currentThread().getName() + " completed execution");
}

public static void completableFutureRunAsync() {
    for(int i=0; i<20; i++) {
        CompletableFuture.runAsync(() -> {
            sampleTask();
        });
    }
}

public static void completableFutureSupplyAsync() {
    for(int i=0; i<20; i++) {
        CompletableFuture.supplyAsync(() -> {
                sampleTask();
                return Thread.currentThread().getName();
            })
                .thenApply(name -> name.toUpperCase())
                .thenAccept(name -> System.out.println(name))
                .exceptionally(e -> {e.printStackTrace(); return null;});
        // by chaining methods this way, everything doesn't get blocked waiting for a
        // single loop to execute, like we did in excecutorServiceSubmitCallables
    }
}
```

## Networking

- Networking in Java is done by Sockets.There are two types of Scoekts we can use
    - ServerScokets - Cretaes a socket that anyone on internet can connect and listen to
    - Socket - Also called client socket, used to connect to any server
- Communication between Client and Server through sockets is done through Streams.
- Input and output streams can be initiated through `getInputStream()` and `getOutputStream()` methods
    from socket.
- Initiating Sockets
    - ServerSocket
        - ServerSocket(int port)
        - ServverSocket(int port, int clientQueueLimit)
        - ServerSocket(int port, int clientQueueLimit, InetAddress serverIP)
        - ServerSocket().bind(port, int clientQueueLimit)
    - Socket
        - Socket(String hostDomainName, int port)
        - Socket(InetAdreess serverIP, int port)
        - Socket(String hostDomainName, int port, InetAddress localAddress, int localPort)
        - Socket(InetAdreess serverIP, int port, InetAddress localAddress, int localPort)
        - Socket() // a coonect method with one of four definitions can be used to connect later
- Network Communication
    - ServerSocket
        - Initate using Constructor
        - Set timeout for connection wait using `setSoTimeout(int timeout)` method
        - Wait for Clinet Request using `accept()` method. This will wait till the timeout set in
            previous step, and will wait indefinitely if not set
        - Usually, `accept()` and its following processing runs in an infinite loop, so
            that server stays online for max time.
    - Socket
        - Constructor / connect() method tried to connect to server based on params, and throws 
            IOException if connection failed.
        - After connection, it does some to and fro conmunication with server, and closes
            as defined by program.

## CryptoGraphy

- A method of encrypting & decrypting data

### Hashing

- Encryption only, no decryption
- HSA-256 algorithm is generally used, and it is big enough to not cause collisions in a universe's lifetime.
- Done through `MessageDigest` class

```java
private void hashText(String s) throws NoSuchAlgorithmException {
    MessageDigest digester = MessageDigest.getInstance("SHA-256");
    byte[] input = s.getBytes();
    byte[] digest = digester.digest(input)
    System.out.println("Input: " + s);
    Utils.printByteArray("Hash"+ digest);
}
```

- Digested strings always have the same length irrespective of input, and it is determined by algorithm.
- Usually used in Password Hashing, Digital Signatures, etc.

### Encryption

- In encryption, we convert a string to a cipher using a key, and use that cipher for communication
    or storage
- Reciever program will have the decryption key (might be same as the encryption key, 
    depending on algorithm), which is used to convert the cipher back to original data string
- Encryptions are categorized as two types
    - Symmetric - if same key is used for encryption and decryption
    - Asymmetric - if different keys are used for encryption and decryption
- Currently, AES (Advanced Encryption Standard) is used to implement Symmetric encryption, where 
    block size is 128 bits, and key size could be 128 / 192 / 256 bits
```java
// Symmetric Example

// Initialize
KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
generator.init(192);
Key key = keyGenerator.generateKey();
Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

byte[] input = "some random string to encrypt".getBytes();
Utils.printText(input);

// Encrypt to Cipher
cipher.init(Cipher.ENCRYPT_MODE, key);
byte[] encryptedInput = cipher.doFinal(input);
Utils.printBytesArray(encryptedInput);

// Decrypt
cipher.init(Cipher.DECRYPT_MODE, key);
byte[] decryptedInput = cipher.doFinal(encryptedInput);
Utils.printText(decryptedInput);
```
- Assymmetric encryption uses RSA / ECC algorithms, which are more suited for this. RSA is not suited for
    long texts, so we generally use it for basic auth only.
```java
// Asymmetric Example

// Initialize
KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
generator.init(1024);
KeyPair keyPair = keyGenerator.generateKeyPair();
Cipher cipher = Cipher.getInstance("RSA");

byte[] input = "some random string to encrypt".getBytes();
Utils.printText(input);

// Encrypt to Cipher
cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPrivate());
byte[] encryptedInput = cipher.doFinal(input);
Utils.printBytesArray(encryptedInput);

// Decrypt
cipher.init(Cipher.DECRYPT_MODE, keyPair.getPublic());
byte[] decryptedInput = cipher.doFinal(encryptedInput);
Utils.printText(decryptedInput);
```

### Signatures

- Signatures are used to validate the data, after recieving it
- `Signature` class in Java is responsible for doing this
- This makes sure we can reject the data if the string is tampered in transit
- Also called Message Authentication Code, and is usually implmented by a HMAC algorithm
- Used to sign keys during transit, so that tampered keys will get auto-rejected

```java
// Initialize
KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
generator.init(1024);
KeyPair keyPair = keyGenerator.generateKeyPair();

String data = "some random string to encrypt";

// sign
Signature signAlgorithm = Signature.getInstance("SHA256WithRSA");
signAlgorithm.initSign(keyPair.getPrivate());
signAlgorithm.update(data.getBytes());
Byte[] signature = signAlgorithm.sign();


// verify
Signature verifyAlgorithm = Signature.getInstance("SHA256WithRSA");
verifyAlgorithm.initVerify(keyPair.getPublic());
verifyAlgorithm.update(data.getBytes());
boolean matches = verifyAlgorithm.verify(signature); // true
```

## Functional Programming

- In Java, functional programming is done using Higher Order Functions, and Functional Interfaces, and Streams
- Higher Order Functions
    - A function that either takes or returns another function
    - Comparators is a good example for this
- Function Interfaces
    - Interface where only one method is not defined, but the rest is
    - These can be implemented by a Lambda Expression
    - Some useful Functional interfaces
        - Predicate(Object o) -> Boolean
        - UnaryOperator(Object o) -> Object
        - BinaryOperator<T>(T o1, T o2) -> T
        - Supplier() -> Object o
        - Consumer(Object o) -> void
    - When creating a functional interface, you can optionally implement `java.util.function.Function`, 
        which comes with some other perks like functional composition methods, like
            - and()
            - or()
            - compose()
            - andThen()

### Streams

- Streams are highly used in Functional programming, and to transform array / collection data
    for processing
- Stream of a collection can be created using `stream()` method, or `Stream.of()` factory method
- Custom streams can be generated using `Stream.builder()` and `Stream.generate()` methods, wihtout need
    of collections
- Random Streams can be created using `Random().double()` or a primitive data type equivalent.
- String can be converted to a stream using `chars()` method, and Files using `Files.lines()` factory
- Some useful stream methods
    - filter(Object o -> Boolean)
    - skip(Integer)
    - map(Object o1 -> Object o2)
    - sorted()
    - count()
    - findFirst()
    - findAny()
    - reduce((Object o1, Object o2) -> Object)
    - parellelStream() // to start a stream for all object in a stream, useful for multi-dimention arrays
    - collect() // to save it as a collection at end
    - ofNullable(Object o) // to return something in case stream is empty
    - close() // in case a terminal operation like collection() is not applied to end the stream
- Careless use of Streams can cause memory leaks, so be sure to close with a terminal operation.

## Spring Boot

- Spring Boot is a popualar Java framework used for building web applications, and is an abstraction
    to Spring Framework in Java
- Best used with Gradle
- Typical architecture would be Controller / REST API Controller -> Business Logic Layer -> Data Access Layer
- Spring has different types of annotations, which are used to specify the type of object. Here are some heavily used ones.

| Annotation | What it does | Annotates | Part of |
|---|---|---|---|
| @SpringBootApplication | Main annotation to start the app | Class | Core Framework |
| @Component | Generic Spring managed component | Class | Core Framework |
| @Configuration | Marks the class as a configuration class | Class | Core Framework |
| @Bean | Marks a factory method, inside a configuration class | Method | Core Framework |
| @AutoWired | Used to say that the Field is auto-instantiated by Spring, because its class is a @Component | Field | Core Framework |
| @Qualifier | Used with @Autowired to give name of the bean we are using, to avoid confusion | Field | Core Framework |
| @Primary | The default @Qualifier @Component | Class | Core Framework |
| @Scope | Sets the scope of a component to a request, session, singleton, etc. | Class | Core Framework |
| @DependsOn | To something is dependent on another thing | Class / Method | Core Framework | 
| @Lazy | Instantiation is done when needed, not at application load. Used with @Bean, @Component, @Configuration or @Autowired | Any | Core Framework |
| @Value | Injects values from properties files | Field | Core Framework |
| @PropertySource | To say which .properties file this @Configuration class is using | Class | Core Framework |
| @RestController | Represents the class that acts as REST API layer. Path specified by @RequestMapping, and defaults to `/` | Class | REST API |
| @RequestMapping | Assignes API Subpath to the RestController | Class | REST API |
| @GetMapping | Marks the method as GET Request | Method | REST API |
| @PostMapping | Marks the method as POST Request | Method | REST API |
| @PutMapping | Marks the method as PUT Request | Method | REST API |
| @PatchMapping | Marks the method as PATCH Request | Method | REST API |
| @DeleteMapping | Marks the method as DELETE Request | Method | REST API |
| @PathVariable | Reads variable value from request path | Field | REST API |
| @RequestParam | Reads variable value from request query | Field | REST API |
| @RequestBody | Reads Request Body data | Field | REST API |
| @ResponseBody | Used to specify that the method responds directly to HTTP reuqest, when using @Controller on class | Method | REST API |
| @ResponseStatus | Used to specify Status Code returned with method / exception class | Method / Class | REST API |
| @RequestHeader | Used to read request headers | Field | REST API |
| @CookieValue | Used to read cookie values | Field | REST API |
| @CroossOrigin | Enables CORS for the request, from a set of domains | Method / Class | REST API | 
| @Controller | Represents a Controller in MVC, not customized for REST APIs | Class | Core Framework |
| @Service | Repesents a class in Business Logic Layer | Class | Core Framework |
| @Repository | Represents a class in Data Access Layer | Class | Core Framework |
| @Entity | Defines a Database Entity | Class | JPA |
| @Transactional | Defines a method as single transaction, handling auto rollback | Method | JPA |

### Spring Security

- [Spring Security](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-security) is a widely adopted package that lets us configure application level security
- This automatically handles common vulnerabilities like 
    - Session fixation
    - Clickjacking
    - Site Request Forgery, etc.
- You can also authorize users / apps through following methods
    - User Name / Password auth
    - SSO / Okta / LDAP
    - App Level Authorization
    - Intra App Authorization (like OAuth)
    - Microservice Security (tokens, JWT)
    - Method Level Security
- Core Concepts
    - Authentication
        - Answers "Who are you?"
        - Uses User ID + some kind of method to authenticate, or multiple of them, like
            - Knowledge Based
                - Password
                - Security Question
            - Possession Based
                - OTP
                - Keys / Certificates
    - Authorization
        - Answers "Can user do this?"
        - Usually a Scope that will have to lookup somewhere
    - Principal
        - Currently logged in account, in context of application
    - Granted Authority
        - List of Authorization Scopes that can be assigned to users
    - Roles
        - Grouping of Authorities, that are assigned to user

### How to Authenticate?

- Add `spring-boot-starter-security` as dependency, and we'll create a new Security configuration class,
    with a `@Configuration` annotation
- As soon as the dependency is added, a default filter is added on top of the app, intercepting every
    request for authentication.
- This filter checks for a UserDetailsService Bean for custom config, but defaults to creating a new user
    with user name `user`, and an auto-generated password (which can be found in logs)
    - A custom default user name and password can be added as `spring.security.user.name` and 
        `spring.security.user.password` in `application.properties` file
- UserDetails Service uses an any `UserDetailsManager` implementation to handle user details. Like,
    - `InMemoryUserDetailsManager` has all the user data added in code, good only for POC apps with no real users
    - `JdbcUserDetailsManager` which uses a DB to store user data.
    - or a Custom Implementation of the `UserDetailsManager` interface, which can be used with other external integrations
- Sample SecurityConfig file looks like this

```java
@Configuration
public class SecurityConfig {

    @Bean
    // PasswordEncoder for encrypting the passwords
    public PasswordEncoder passwordEncoder() {
        // return NoOpPasswordEncoder.getInstance(); // for test
        return new BCryptPasswordEncoder(); // for prod
    }

    @Bean
    // using in-memory user store
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        return new InMemoryUserDetailsManager();
    }

    @Bean
    // using JDBC user store
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    // to create test users, optional
    public CommandLineRunner createInitialUser(
            UserDetailsManager userDetailsManager,
            PasswordEncoder passwordEncoder) {

        return args -> {
            if (!userDetailsManager.userExists("admin")) {

                UserDetails user = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .roles("ADMIN", "USER")
                        .build();

                userDetailsManager.createUser(user);
            }
            if (!userDetailsManager.userExists("user")) {

                UserDetails user = User.builder()
                        .username("user")
                        .password(passwordEncoder.encode("user123"))
                        .roles("USER")
                        .build();

                userDetailsManager.createUser(user);
            }
        };
    }
}
```

- For JDBC based auth, we need to define some other configs like a DataSourceConfig, and an SQL schema
    file for Spring to initialize DB

```java
@Configuration
public class SecurityConfig {

    // configs from applicaton.properties file
    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Bean
    // Initialize a datasource for JDBC Auth
    public DataSource dataSource() {

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();

        dataSource.setDriverClassName(driverClassName);
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        return dataSource;
    }
}
```

```SQL
-- Location: src/main/resources/schema.sql

DROP TABLE IF EXISTS authorities;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       username VARCHAR(50) NOT NULL PRIMARY KEY,
                       password VARCHAR(500) NOT NULL,
                       enabled BOOLEAN NOT NULL
);

CREATE TABLE authorities (
                             username VARCHAR(50) NOT NULL,
                             authority VARCHAR(50) NOT NULL,
                             CONSTRAINT fk_authorities_users
                                 FOREIGN KEY (username) REFERENCES users(username)
);

CREATE UNIQUE INDEX ix_auth_username
    ON authorities (username, authority);
```

- For JPA based authentication, we need to give our custom implementations of UserDetails and 
    UserDetailsService, and Autowire the custom UserDetailsService into Config class.
- This is on top of JPA implementations like Entity class and Repository interface for each DB table

```java
// Custom UserDetails implementation
public class MyUserDetails implements UserDetails {

    private String username;
    private String password;
    private List<GrantedAuthority> authorities;
    private boolean active;

    MyUserDetails() {
        this.username = "user";
    }

    public MyUserDetails(User user) {
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.active = user.isActive();
        this.authorities = Arrays.stream(user.getRoles().split(","))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    public MyUserDetails(String username) {
        this.username = username;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return active;
    }

    @Override
    public boolean isAccountNonLocked() {
        return active;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return active;
    }

    @Override
    public boolean isEnabled() {
        return active;
    }
}
```

```java
// Custom UserDetailsService implementation

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findByUsername(username);
        user.orElseThrow(() -> new UsernameNotFoundException("Username not found"));
        return user.map(MyUserDetails::new).get();
    }
}
```

```java
// Witing it to SecurityConfig class

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    UserDetailsService userDetailsService;

    // other auth logic

}
```


### How to Authorize?

- As of 2026, Spring uses a `securityFilterChain` bean for authorizing requests. This takes a HttpSecurity
    object as a param, lets us add config, `build()` method returns an object of type
    `SecurityFilterChain`, which Spring Boot uses as a filter after authentication.
- HttpSecurity method `authorizeHttpRequests` lets us add rules for filtering out based on roles.
- Rules are executed in the precedence we add, so make sure to add rules from most restricted to least
    restricted orders
- This bean must be in Security Config class, along with `EnableWebSecurity` tag
```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth 
                    // add rules here, from most restricted to least restricted, by chaining auth
                        .requestMatchers("/admin").hasRole("ADMIN") // matching requests using paths
                        .requestMatchers("/user").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/**").permitAll() // an exception for public pages
                        .anyRequest().authenticated()
            ).formLogin(Customizer.withDefaults());
            // using a form for user to login
        return http.build();
    }
}
```

#### With JWT

- JSON Web Token - has 3 parts, which contain following data
    - Header
        - alg(rithm used for encryption)
        - typ(e of token, usually "jwt")
    - Claims / Payload / Body
        - sub(ject - acts as a user identifier)
        - iat (Issued AT, in epoch time)
        - exp (optinal - expiry time)
        - other metadata about user
    - Signature
        - checksum of header and claims, signed by a salt. This is used to check for tampering
- Speciality of JWT is - you don't need to lookup into DB for token validity. Reject request if
    signature is invalid
- To use JWT auth using Spring Boot, we need to use an external library like jjwt (others can also be used)
- First, we define a Service that can be used to encode / decode tokens
```java
@Service
public class JwtUtil {

//    @Value("${app.jwt.secret}")
//    String jwtSecret;
//    SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

    SecretKey key = Jwts.SIG.HS256.key().build();
    // Good practice is to get this from app secrets, so all the requests will have a consistent sign

    private Claims extractClaims(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractClaims(token);
        return claimsResolver.apply(claims);
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Boolean isTokenExpired(String token) {
        final Date expiration = extractExpiration(token);
        return expiration.before(new Date());
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return  (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .subject(subject)
                .claims(claims)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key).compact();
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<String, Object>();
        String subject = userDetails.getUsername();
        return createToken(claims, subject);
    }
}
```
- Then, we intercept all the requests going to spring using a custom filter, specifically to check
    and validate Bearer token that is used with JWT.
- Here, we are intercepting to validate our Bearer token, and then sending UserNamePassowordToken that is
    used by Spring here downstream.
```java
@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    MyUserDetailsService myUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String username = null;
        String token = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            username = jwtUtil.extractUsername(token);
        }

        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = myUserDetailsService.loadUserByUsername(username);

            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetails(request));

            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        }

        filterChain.doFilter(request,response);
    }
}
```
- And configure it to execute before the actual Spring Boot's filter
```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable()) // keep this disabled for local testing
        .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                        .requestMatchers("/user**").hasRole("USER")
                        .requestMatchers("/admin**").hasRole("ADMIN")
                        .requestMatchers("/authenticate").permitAll()
                        // leaving this out to let users authenticate.
                        // Add that logic in this API definition
                        .requestMatchers("/").permitAll()
                        .anyRequest().authenticated()
        )
        .sessionManagement(sessionManagementRequestMatcherRegistry ->
                sessionManagementRequestMatcherRegistry.
                sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                // making the sessions stateless, so session tokens (login / logout)
                // won't be added by Spring Boot
        )
        .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
        // and finally, add our custom filter to check for Bearer token
    return http.build();
}
```

#### OAuth

- Used for authorization between two Applications
- Terms
    - (Protected) Resource - Whatever things that the asking app needs access on
    - Resource Owner - User we are authenticating with
    - Resource Server - App which has these resources
    - Client - App asking for access on Resource
    - Authorization Server - Issues tokens to client
- Authorization Flow -> The complete worksflow (3 legged, for tokens that live on server for a long time)
    - User has to login to Client Service
    - Client Requests a Token from Authorization Server
    - Authorization Server send a prompt to Resource Owner for approval on scopes
    - Resource Owner grants approval
    - Authorization Server sends Authorization Token
    - Client Sends it back to Authorization Server for Access Token
    - Auth Server sends Access Token to Client
    - Client sends requests to Resource Server with this Access Token
    - Resource Server validates token, and responds with data
- Implicit Flow -> a Shorter version, skips Authorization token part (less secure, for shorter TTLs, on Web Apps)
    - User has to login to Client Service
    - Client Requests a Token from Authorization Server
    - Authorization Server send a prompt to Resource Owner for approval on scopes
    - Resource Owner grants approval
    - Auth Server sends Access Token to Client
    - Client sends requests to Resource Server with this Access Token
    - Resource Server validates token, and responds with data
- Client Credentials Flow (between two microservices)
    - Client Requests a Token from Authorization Server
    - Auth Server validates Client ID and Credentials (let's say client secret / certifiate / federated creds / trust boundary)
    - Auth Server sends Access Token to Client
    - Client sends requests to Resource Server with this Access Token
    - Resource Server validates token, and responds with data
- Single Sign On (works only when OAuth providers are really well known and trusted)
    - In signup page, you ask user to authorize with one of OAuth providers (Google, GitHub, Microsoft, etc)
    - Since they're already logged in to one of these on the browser, they grant you an authorization token
        for this user
    - This offloads the Authentication burden on your app, and is secure because those big names can't
        mess up in thier authentication

### Actuators

- Actuators bring production-ready features to app, like monitoring, gathering metrics, etc.
- Can be injected to spring by using `spring-boot-starter-actuator` dependency

| Actuator Endpoint | URL | Description |
|---|---|---|
| health | `/actuator/health` | Displays application health status |
| info | `/actuator/info` | Displays application information |
| beans | `/actuator/beans` | Lists all Spring beans |
| env | `/actuator/env` | Displays environment properties |
| configprops | `/actuator/configprops` | Displays configuration properties |
| metrics | `/actuator/metrics` | Displays application metrics |
| loggers | `/actuator/loggers` | Views and modifies logging levels |
| mappings | `/actuator/mappings` | Displays all request mappings |
| conditions | `/actuator/conditions` | Displays auto-configuration conditions |
| caches | `/actuator/caches` | Displays cache information |
| scheduledtasks | `/actuator/scheduledtasks` | Displays scheduled tasks |
| threaddump | `/actuator/threaddump` | Displays thread dump |
| heapdump | `/actuator/heapdump` | Downloads JVM heap dump |
| shutdown | `/actuator/shutdown` | Shuts down the application |
| httpexchanges | `/actuator/httpexchanges` | Displays HTTP request-response exchanges |
| auditevents | `/actuator/auditevents` | Displays audit events |
| flyway | `/actuator/flyway` | Displays Flyway migration details |
| liquibase | `/actuator/liquibase` | Displays Liquibase migration details |
| prometheus | `/actuator/prometheus` | Exposes metrics for Prometheus |
| logfile | `/actuator/logfile` | Displays application log file |
| startup | `/actuator/startup` | Displays application startup information |
| quartz | `/actuator/quartz` | Displays Quartz scheduler information |
| sessions | `/actuator/sessions` | Displays Spring Session information |
| integrationgraph | `/actuator/integrationgraph` | Displays Spring Integration graph |

- By default, only health and info endpoints are enabled. Rest should be enabled by adding a comma
    separated list in `management.endpoints.web.exposure.include` property

