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
