# Object-Oriented Programming — Classes & Objects

## Class vs Object (VVI)

| | Class | Object |
|---|---|---|
| What it is | a **logical construct** | **physical reality** |
| In memory | takes **no space** by itself — it is only a blueprint / template | **occupies space in memory** |
| Describes | which properties (data) a thing has | one actual thing, with real values for those properties |

```
Class   → logical construct      (the design)
Object  → physical reality       (the real thing — occupies space in memory)
```
One class can be used to create **many objects**, and every object has **its own copy** of the values.

---

## Example 1 — `Student`

A **class** groups the properties that every student has:

```
Student
────────────────────────
roll no,  name,  marks
```

Three **objects** (instances) made from this class, each with its own values:

```
                         Student
                    ( roll no, name, marks )
                  /           |            \
     student1            student2             student3
  14, Kunal, 82.9      28, Rahul, 92.7      33, Anais, 95.89
```

| Object | roll no | name | marks |
|---|---|---|---|
| `student1` | 14 | Kunal | 82.9 |
| `student2` | 28 | Rahul | 92.7 |
| `student3` | 33 | Anais | 95.89 |

The **class** is written **once**; the **objects** are the actual students. Each student has a different roll no, name and marks.

### In Java

```java
class Student {
    int rno;
    String name;
    float marks;
}
```
Creating the objects with `new`:
```java
Student student1 = new Student();
student1.rno = 14;
student1.name = "Kunal";
student1.marks = 82.9f;

Student student2 = new Student();
student2.rno = 28;
student2.name = "Rahul";
student2.marks = 92.7f;
```

---

## Example 2 — `Car`

```
Car
────────────────────────
engine,  price,  seats
```

| Object | engine | price | seats |
|---|---|---|---|
| Maruti | petrol engine | 1 lakh | 4 |
| Ferrari | diesel engine | 2 crore | 2 |
| Audi | electric engine | 1 crore | 4 |

```
                        Car
                 ( engine, price, seats )
              /           |             \
         Maruti        Ferrari          Audi
   petrol, 1 lakh, 4  diesel, 2 crore, 2  electric, 1 crore, 4
```
One `Car` class — three different car objects.

```java
class Car {
    String engine;
    double price;
    int seats;
}
```

---

## Creating an Object — the `new` Keyword (VVI)

`new` **creates the object** — it asks for space in memory and builds the object there.

You have already been doing this:
```java
ArrayList<Integer> list = new ArrayList<>();
//                        ^^^
//        `new` creates an ArrayList OBJECT in memory
```
`ArrayList` is a **class** (the blueprint); `list` refers to one **object** made from it.

---

## Objects in Memory — References

An object lives in memory, and the variable you write in code does **not** hold the object itself — it holds a **reference** (a way to reach the object).

```
   STACK                          HEAP
 ┌─────────┐                ┌──────────────────┐
 │   a  ───┼──────────────► │  object          │
 │         │                └──────────────────┘
 │   b  ───┼──────────────► ┌──────────────────┐
 │         │                │  object          │
 └─────────┘                └──────────────────┘
 reference variables            real objects
```
- **`a`, `b`** are **reference variables** — they point to objects.
- The **objects** are the physical thing that **occupies space in memory**.

```java
Student a = new Student();     // a → one Student object
Student b = new Student();     // b → another Student object
```
(The drawing in the sketch is partly covered, so the right-hand side shows only the arrows from `a` and `b` into the object area.)

---

## Declaring vs Creating an Object — Compile Time vs Runtime

```java
class Student {
    int rno;
    String name;
    float marks;
}
```
Making an object takes **two steps**, and they can be written separately:

```java
Student student1;                 // 1. declare — a reference variable of type Student
student1 = new Student();         // 2. initialize — create the object and store its reference
```
or in one line:
```java
Student student1 = new Student();
```

| Part | When it happens | What it does |
|---|---|---|
| `Student student1` | **compile time** | declares the reference variable `student1` (its name and type are known before the program runs) |
| `new Student()` | **runtime** | creates the object **while the program is running** |

(Until `new` runs, `student1` has **no object** to point to.)

### What Is `Student()`? — the Constructor (VVI)

The circled `Student()` after `new` (the `?` in the sketch) is the **constructor**.

> **A constructor is a special function that runs when you create an object, and it allocates some variables.**

So `new Student()` runs the constructor of the `Student` class, which sets up the object's variables (`rno`, `name`, `marks`). Its name is the **same as the class name**.

### What Does `new` Do? (VVI)

> **`new` dynamically allocates memory and returns a reference to it.**

- **Dynamically** → the memory is allocated **at runtime**, not before the program runs.
- It returns a **reference**, which is stored in `student1`.

```
   STACK                          HEAP
 ┌───────────┐              ┌──────────────┐
 │ student2 ─┼────────────► │   ( object ) │
 │           │              └──────────────┘
 │ student1 ─┼────────────► ┌──────────────┐
 │           │              │ rno          │
 └───────────┘              │ name         │
                            │ marks        │
                            └──────────────┘
```
Objects live in the **heap**; the reference variables (`student1`, `student2`) live in the **stack** and point to them.

### The Dot Operator `.`

The **dot operator** reaches the variables **inside** an object:

```java
System.out.println(student1.rno);       // prints 14
```
`student1.rno` means "the `rno` of the object that `student1` refers to". Each object has its own `rno`, so `student2.rno` is a different value.

---

## Constructor with Arguments — Binding Values to the Object

**What:** give the values at the moment the object is created.

```java
Student kunal = new Student(13, "Kunal Kushwaha", 84.3f);
```
The `Student(...)` after `new` is the constructor, and now it receives **arguments** — `13`, `"Kunal Kushwaha"`, `84.3`.

> The constructor is a **special type of function in the class**. Its job is to **bind these arguments with the object** — the values you pass become the values of that object's variables.

### Default Values vs Constructor Values (VVI)

When an object is created, its variables first get **default values**; the constructor then **replaces** them with the arguments.

```
Student (the class — default values)
┌────────────────────┐
│ rno   = 0          │
│ name  = null       │
│ marks = 0.0        │
└────────────────────┘
        │ new kunal                         │ rahul
        ▼                                   ▼
┌────────────────────────────┐      ┌────────────────────────────┐
│ rno   = 13                 │      │  its OWN rno, name, marks  │
│ name  = "Kunal Kushwaha"   │      │                            │
│ marks = 84.3               │      │                            │
└────────────────────────────┘      └────────────────────────────┘
```
Every `new` makes a **separate object**, and each one has **its own** copy of `rno`, `name` and `marks`. Setting `kunal`'s values does not touch `rahul`'s.

| Variable | Default value |
|---|---|
| `int rno` | `0` |
| `String name` | `null` |
| `float marks` | `0.0` |

### Code — Writing the Constructor

```java
class Student {
    int rno;
    String name;
    float marks;

    // constructor: same name as the class, no return type
    Student(int r, String n, float m) {
        rno = r;              // bind the arguments to this object's variables
        name = n;
        marks = m;
    }
}
```
```java
Student kunal = new Student(13, "Kunal Kushwaha", 84.3f);
Student rahul = new Student(28, "Rahul", 92.7f);

System.out.println(kunal.rno);        // 13
System.out.println(rahul.name);       // Rahul
```
Once you write a constructor **with arguments**, `new Student()` (with no arguments) no longer works unless you also write a constructor that takes none.

---

## Two References, One Object

```java
Student one = new Student();
Student two = one;
```
`new` runs **once**, so there is only **one object**. `two = one` copies the **reference**, not the object — both variables now point to the **same** object:

```
   STACK                      HEAP
 ┌─────────┐              ┌──────────────┐
 │ two ────┼────────────► │              │
 │         │         ┌──► │   (object)   │
 │ one ────┼─────────┘    │              │
 └─────────┘              └──────────────┘
```
So a change made through one name is seen through the other:
```java
two.rno = 10;
System.out.println(one.rno);      // 10 — same object
```

---

## Garbage Collection (GC)

An object stays in the heap only while something **refers** to it.

```
   STACK                       HEAP
 ┌─────────┐              ┌──────────────┐
 │ a ──────┼────────────► │  object 1    │   ← has a reference → stays
 └─────────┘              └──────────────┘
                          ┌──────────────┐
                          │  object 2    │   ← no reference points here → garbage
                          └──────────────┘ ──► GC removes it
```
- An object with **no reference** pointing to it can never be used again — it is **garbage**.
- The **garbage collector (GC)** is the part of Java that **frees the memory** of such objects when it runs. You do not delete objects yourself.

In the second sketch, `obj` points to one object. The other objects in the heap (circled) have no reference, so they are cleaned up when the **GC runs**.

---

## The `final` Keyword

`final` means **"this cannot be changed after it is set"**.

### `final` with a Primitive

```java
final int INCREASE = 2;
```
- The value is **fixed** — `INCREASE = 3;` gives a compile error.
- **Always initialize while declaring** a `final` variable.
- Constants are written in **UPPER CASE** by convention.

### `final` with an Object Reference (VVI)

```java
final Student kunal = new Student();

kunal.name = "new name";          // ✓ allowed — the object's data can change
kunal = new Student();            // ✗ error — cannot point to another object
```
`final` locks the **reference** (the variable `kunal`), **not the object**:
- **Allowed:** changing the values **inside** the object (`kunal.name = …`).
- **Not allowed:** making `kunal` refer to **another object** (`kunal = other object`).

---

## `static` — One Copy Shared by All Objects

**Example:** a `Human` class.

```
Human
──────────────────────────────────
age, name, salary, married         ← every object gets its OWN copy of these
pop = 1 → 2 → 3                    ← ONE value, shared by all the objects
```
- `age`, `name`, `salary`, `married` are **object variables** — each human has different values.
- `pop` (population) is **not about one human** — it is about **all of them**. There should be **one** `pop`, not one per object.

```
                         Human
                 ( pop = 1 → 2 → 3 )              ← one shared pop
              /             |              \
   13, Kunal, F        (3rd object)       35, Rahul, T
   object 1              object 2           object 3
```
Each time a human is created, the **same** `pop` goes up by one. The sketch crosses out `1` and `2` and circles `3`: there is only **one** variable, and its value was **overwritten** each time — after 3 objects it holds `3`.

### The `static` Keyword (VVI)

A variable declared **`static`** belongs to the **class**, not to any object. There is **one copy**, shared by **every** object of the class.

```java
class Human {
    int age;                          // one per object
    String name;                      // one per object
    int salary;                       // one per object
    boolean married;                  // one per object

    static long population;           // ONE for the whole class, shared

    Human(int a, String n, boolean m) {
        age = a;
        name = n;
        married = m;
        Human.population++;           // every new human adds 1 to the shared count
    }
}
```
```java
Human one   = new Human(13, "Kunal", false);     // population = 1
Human two   = new Human(25, "Anil", false);      // population = 2   (an example middle object)
Human three = new Human(35, "Rahul", true);      // population = 3

System.out.println(Human.population);            // 3
```
- A **static** variable is reached through the **class name**: `Human.population`.
- `salary` etc. stay **separate** for each object, while `population` is a **single** value.

| | Object variable (`age`, `name`, …) | `static` variable (`population`) |
|---|---|---|
| Belongs to | each **object** | the **class** |
| Copies | one **per object** | **one** in total |
| Changes seen by | only that object | **all** objects |
| Accessed as | `one.age` | `Human.population` |

---

## Inheritance

### ① The Idea

In real life, **children inherit** things from their **parents**: money, human traits, values.

```
Parents   ──────────►   Children
(money, human traits, values)  → passed down
```

### In OOP

A **child class** inherits the properties of a **base class**:

```
┌──────────────────┐
│    Base class    │
│      l, w, h     │       ← the child class is inheriting
└────────┬─────────┘         properties from the base class
         │
         ▼
┌──────────────────┐
│    Child class   │
│      weight      │       ← its own extra property
└──────────────────┘
```
The child gets **everything the base class has** (`l`, `w`, `h`) **plus** what it adds itself (`weight`).

### The `extends` Keyword (VVI)

Example from the sketch — a `Box` (base class) and a `BoxWeight` (child class):

```java
class Box {                        // base class
    double l;
    double w;
    double h;
}

class BoxWeight extends Box {      // child class: inherits l, w, h from Box
    double weight;                 // + its own variable
}
```
(In the sketch the generic names are `class Child extends Base { int weight; }`.)

```java
BoxWeight box = new BoxWeight();

box.l = 10;                        // from the base class
box.w = 5;
box.h = 2;
box.weight = 3;                    // from the child class
```
The child object can use **all four** variables: `l`, `w`, `h` and `weight`.

### What `new Child()` Does

> **`new Child()` also initializes the parent class variables.**

A child object **contains** the parent's variables too, so creating it sets up **both** parts:
```
reference ───►  HEAP:  ┌──────────────────────────┐
(box)                  │ l, w, h      (from Box)  │
                       │ weight   (from BoxWeight)│
                       └──────────────────────────┘
```
(Java runs the parent's constructor first, then the child's — more on this later.)

### Another Example — `Species`

```
              Species
               age                ← common to every species
             /        \
         Human          Fish
```
`Human` and `Fish` both **extend** `Species`, so both **inherit `age`**:
```java
Human kunal = new Human();
kunal.age = 20;                    // `age` comes from Species
```
Put what is **common** in the **base class**; the child classes add only what is **different**.

---

## Types of Inheritance

### ① Single Inheritance

**One class extends another class.**
```
 Box
  │
  ▼
 BoxWeight
```
```java
class Box { double l, w, h; }
class BoxWeight extends Box { double weight; }
```

### ② Multilevel Inheritance

A **chain**: a class extends a class, which in turn extends another class.
```
 Box
  │
  ▼
 BoxWeight
  │
  ▼
 BoxPrice
```
```java
class Box { double l, w, h; }
class BoxWeight extends Box { double weight; }
class BoxPrice extends BoxWeight { double cost; }
```
`BoxPrice` gets `weight` from `BoxWeight` **and** `l, w, h` from `Box` (through `BoxWeight`).

### ③ Multiple Inheritance — Not Allowed in Java

**One class extending more than 1 class.**

> **Not allowed in Java.** (We will do this with **interfaces**.)

```
   A (n = 5)       B (n = 10)
        \           /
         ▼         ▼
              C
```
```java
class C extends A, B { }          // ✗ compile error in Java
```
**Why it is a problem:** both parents have a variable `n`, so which one does `C` get?
```java
C obj = new C();
obj.n                              // ?  5 (from A) or 10 (from B)?  — ambiguous
```
This confusion is why Java does **not** allow it (i.e. **not in Java**).

### ④ Hierarchical Inheritance

**One class is inherited by many classes.**
```
            A
        /   |   \
       ▼    ▼    ▼
       B    C    D
```
```java
class A { }
class B extends A { }
class C extends A { }
class D extends A { }
```
Allowed in Java — each child extends only **one** class (`A`), but `A` has **many** children (like `Species` → `Human`, `Fish`).

### ⑤ Hybrid Inheritance

**A combination of single and multiple inheritance.**
```
          A
        /   \
       ▼     ▼
       B     C
        \   /
         ▼ ▼
          D
```
`D` extends **both** `B` and `C`, which is multiple inheritance — so this is **not in Java** either. (Check the **interfaces** lecture.)

### A Class Cannot Extend Itself

The sketch also shows `Box` with an arrow looping back to itself, crossed out:
```java
class Box extends Box { }          // ✗ a class cannot inherit from itself
```

### Summary of the Types

| # | Type | Meaning | In Java? |
|---|---|---|---|
| 1 | Single | one class extends another class | ✓ |
| 2 | Multilevel | `A → B → C` chain | ✓ |
| 3 | Multiple | one class extends **more than one** class | ✗ (use interfaces) |
| 4 | Hierarchical | one class inherited by **many** classes | ✓ |
| 5 | Hybrid | single + multiple combined | ✗ (use interfaces) |

---

## Polymorphism

**Poly** + **morphism**:
```
Poly      →  many
Morphism  →  ways to represent
```
**Polymorphism = many ways to represent** the same thing.

### Example — Shapes and `area()`

```
                 Shapes
                 area ?
             /      |       \
        Triangle  Square   Circle
```
Every shape has an **area**, but the area is **calculated differently** for each one:

| Shape | area |
|---|---|
| Triangle | `½ × base × height` |
| Square | `side × side` |
| Circle | `π × radius × radius` |

It is the **same name** (`area`) with **many forms** — one for each shape. A call like `shape.area()` gives the right result **for that kind of shape**.

```java
class Shapes {
    double area() {
        return 0;
    }
}

class Triangle extends Shapes {
    double base, height;
    double area() {
        return 0.5 * base * height;
    }
}

class Square extends Shapes {
    double side;
    double area() {
        return side * side;
    }
}

class Circle extends Shapes {
    double radius;
    double area() {
        return Math.PI * radius * radius;
    }
}
```
### Types of Polymorphism

#### ① Compile Time / Static Polymorphism

> **Achieved via method overloading.**

**Overloading:** the **same name**, but the **types, arguments, return types and ordering can be different**.

**Example: multiple constructors**
```java
class A {
    int x, y;

    A() {                          // no arguments
        x = 0;
        y = 0;
    }

    A(int p, int q) {              // two arguments
        x = p;
        y = q;
    }
}
```
```java
A a  = new A();                    // calls the first constructor
A a2 = new A(3, 4);                // calls the second constructor
```
Same name `A(...)`, different arguments — Java picks the right one by looking at the arguments **while compiling**, which is why it is **compile time** polymorphism.

The same works for ordinary methods:
```java
static int sum(int a, int b)           { return a + b; }
static int sum(int a, int b, int c)    { return a + b + c; }
static double sum(double a, double b)  { return a + b; }
```
(Note: the **argument list** — number, types or order — must differ. A different **return type alone** is not enough.)

#### ② Runtime / Dynamic Polymorphism

> **Achieved by method overriding.**

**Overriding:** the child class gives **its own version** of a method it inherited from the parent — **same name, same arguments**.

```java
class Shapes {
    void area() {
        System.out.println("Area of a shape");
    }
}

class Circle extends Shapes {
    @Override
    void area() {                          // overrides Shapes.area()
        System.out.println("Area of a circle");
    }
}
```

### Upcasting — `Parent obj = new Child();` (VVI)

```java
Shapes obj = new Circle();     // a Parent reference holding a Child object
obj.area();                    // which area() will run?
```
> **Here, which method will be called depends on the object** (`Circle`), **not on the reference type** (`Shapes`). So `Circle`'s `area()` runs.

This is known as **upcasting**: a **parent-type reference** pointing to a **child-type object**.

### How Java Determines This — Dynamic Method Dispatch

> **How Java determines which method to call: dynamic method dispatch.**

- The decision is made at **runtime**, by looking at the **actual object** `obj` refers to.
- This is **how overriding works**.

```
 Shapes obj = new Circle();
  ↑ reference type       ↑ object type → decides which area() runs
  (compile time)          (runtime)
```
Because of this, **one** `Shapes` reference can hold a `Triangle`, a `Square` or a `Circle`, and `obj.area()` gives the right area every time — the many forms of **polymorphism**.

(Through a `Shapes` reference you can only **use what `Shapes` declares**; the **overridden version** of those methods runs.)

### Compile Time vs Runtime Polymorphism

| | ① Compile time / static | ② Runtime / dynamic |
|---|---|---|
| Achieved by | method **overloading** | method **overriding** |
| Same name, but | arguments (types / number / order) differ | same arguments, **different class** (child redefines parent's method) |
| Decided | while **compiling** | while the program **runs** (dynamic method dispatch) |
| Example | `new A()` vs `new A(3, 4)` | `Shapes obj = new Circle(); obj.area();` |

---

## Encapsulation

> **Wrapping up the implementation of the data members and methods in a class.**

The **data** (variables) and the **methods** that work on that data are bundled together in **one unit — the class**.

```java
class Student {
    int rno;                       // data members
    String name;
    float marks;

    void display() {               // method that works on that data
        System.out.println(rno + " " + name + " " + marks);
    }
}
```
Everything about a student — its data and what it can do — lives inside the `Student` class.

---

## Abstraction

> **Hiding unnecessary details and showing valuable information.**

The user of a class sees **what it does**, not **how it does it**. For example, you call `list.add(5)` without knowing how `ArrayList` stores the elements internally.

---

> **For in-depth → check the video and notes.** (Encapsulation and abstraction are covered in detail there.)

---

## Packages

A **package** is a **group of related classes** kept together — like a folder for classes. Packages keep large programs organised and stop class names from clashing.

```
                 Packages
               /          \
        User defined      In-built
            ✓
```
- **User defined:** packages **you** create for your own classes (the one the lecture focuses on, ticked in the sketch).
- **In-built:** packages that **come with Java**.

### In-built Packages — the `java` Package

```
                              java
     /        |        |         |        |       \
   lang       io      util     applet     awt      net
    ✓                  │
                  data structures
```
| Package | What it holds |
|---|---|
| `java.lang` | core classes (`String`, `Math`, `System`, …) — **imported automatically** ✓ |
| `java.io` | input / output |
| `java.util` | **data structures** (`ArrayList`, `HashMap`, …) |
| `java.applet` | applets |
| `java.awt` | graphical user interface (GUI) classes |
| `java.net` | networking |

> **Collections → separate video.** (`java.util` and the collections framework are covered there.)

Using a class from a package:
```java
import java.util.ArrayList;            // bring ArrayList in from java.util

ArrayList<Integer> list = new ArrayList<>();
```
`java.lang` needs no `import`; that is why `String` and `System.out.println` work without one.

---

## Summary

- A **class** is a template — a **logical construct**; it takes no memory.
- An **object** is a real instance of a class — **physical reality**; it **occupies space in memory**.
- **`new`** creates an object.
- A variable like `a` or `b` holds a **reference** to the object, not the object itself.
- Many objects can be created from one class, each with **its own values**.
- `Student student1` is the declaration (**compile time**); `new Student()` creates the object (**runtime**).
- `Student()` is the **constructor** — a special function that runs when an object is created.
- `new` **dynamically allocates memory and returns a reference** to it.
- The **dot operator** (`student1.rno`) accesses the variables of an object.
- A constructor with arguments (`new Student(13, "Kunal Kushwaha", 84.3f)`) **binds the arguments to the object**.
- Variables start with **default values** (`0`, `null`, `0.0`); the constructor replaces them. Every object has its **own copy**.
- `Student two = one;` copies the **reference** — both names point to the **same object**.
- An object with **no reference** is garbage; the **garbage collector (GC)** frees its memory.
- A **`static`** variable belongs to the **class**: one copy shared by all objects (e.g. `Human.population`).
- **Inheritance:** a child class gets the properties of a base class using **`extends`** (`class BoxWeight extends Box`).
- `new Child()` also **initializes the parent class variables**.
- **Types of inheritance:** single, multilevel and hierarchical work in Java. **Multiple** and **hybrid** are **not allowed** (interfaces are used instead).
- **Polymorphism** = poly (many) + morphism (ways to represent): the same name (`area()`) can behave in many ways, e.g. for `Triangle`, `Square`, `Circle`.
- **Compile time (static)** polymorphism = **method overloading** (same name, different arguments, e.g. multiple constructors).
- **Runtime (dynamic)** polymorphism = **method overriding**; `Parent obj = new Child();` is **upcasting**, and Java picks the method using **dynamic method dispatch**.
- **Encapsulation:** wrapping up the implementation of the data members and methods in a class.
- **Abstraction:** hiding unnecessary details and showing valuable information.
- `final` fixes a variable: always **initialize while declaring**. For an object, the **reference** can't change, but the object's **data can**.
- **Packages** group related classes: **user defined** and **in-built** (`java.lang`, `io`, `util`, `applet`, `awt`, `net`). `java.util` has the data structures (collections are a separate video).