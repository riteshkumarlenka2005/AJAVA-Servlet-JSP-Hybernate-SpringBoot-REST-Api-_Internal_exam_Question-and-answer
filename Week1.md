# Week 1 Notes

# Core Java – Comprehensive Professional Trainer Notes

## 1. Introduction to Java

Java is a high-level, object-oriented, general-purpose programming language originally developed by Sun Microsystems and now maintained by Oracle Corporation. It was designed with the primary goal of being platform-independent, secure, robust, and scalable for enterprise-level applications.

Java follows the principle of “Write Once, Run Anywhere (WORA)”, meaning that compiled Java programs can run on any system that has a compatible Java Virtual Machine (JVM), without requiring recompilation.

Java is extensively used in:

• Enterprise applications

• Web and backend development

• Mobile applications (Android)

• Cloud-based systems

• Distributed and networked systems

Key Characteristics of Java:

• Simple and familiar syntax derived from C/C++

• Strongly typed language

• Automatic memory management

• Built-in exception handling

• Rich standard library (Java API)

Example Program:

class HelloWorld {

public static void main(String[] args) {

System.out.println("Hello, Java World");

}

}

## 2. Java Architecture: JVM, JRE, and JDK

Java architecture consists of three major components that work together to execute Java programs.

Java Virtual Machine (JVM):

The JVM is the heart of Java’s platform independence. It executes the compiled bytecode and converts it into machine-specific instructions. JVM also manages memory allocation, garbage collection, and runtime security.

Java Runtime Environment (JRE):

The JRE provides the environment required to run Java applications. It consists of the JVM along with core libraries and supporting files. JRE does not include development tools.

Java Development Kit (JDK):

The JDK is a complete software development kit used by developers. It includes the JRE, compiler (javac), debugger, documentation tools, and other utilities.

Program Execution Flow:

1. Java source code (.java file) is written by the programmer

2. Java compiler converts source code into bytecode (.class file)

3. JVM loads, verifies, and executes the bytecode

## 3. Data Types in Java

Java is a strongly typed language, meaning every variable must have a defined data type. Data types specify the size, range, and type of values that can be stored.

Primitive Data Types:

• byte – 1 byte

• short – 2 bytes

• int – 4 bytes

• long – 8 bytes

• float – 4 bytes

• double – 8 bytes

• char – 2 bytes (Unicode)

• boolean – 1 bit

Non-Primitive Data Types:

• Arrays

• Classes

• Objects

• Interfaces

• Strings

Example:

int age = 30;

double salary = 55000.75;

char grade = 'A';

boolean isActive = true;

## 4. Variables and Scope

Variables are containers used to store data values. In Java, variables are classified based on their scope and lifetime.

Types of Variables:

1. Local Variables – Declared inside methods and blocks

2. Instance Variables – Declared inside class but outside methods

3. Static Variables – Declared using static keyword, shared across objects

Scope determines where the variable can be accessed, while lifetime determines how long it remains in memory.

## 5. Scanner Class for Input Handling

The Scanner class in Java is used to read input from different sources such as keyboard, files, or streams. It belongs to the java.util package.

Commonly Used Methods:

• nextInt()

• nextDouble()

• next()

• nextLine()

Example:

import java.util.Scanner;

class InputExample {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.print("Enter a number: ");

int num = sc.nextInt();

System.out.println("Entered value: " + num);

}

}

## 6. Arrays in Java

An array is a fixed-size data structure that stores elements of the same data type in contiguous memory locations.

Types of Arrays:

• One-dimensional arrays

• Two-dimensional arrays

• Multidimensional arrays

Advantages:

• Fast access using index

• Efficient memory usage

Limitations:

• Fixed size

• Insertion and deletion are expensive

Example:

class ArrayExample {

public static void main(String[] args) {

int[] arr = {10, 20, 30, 40};

for (int i : arr) {

System.out.println(i);

}

}

}

## 7. Linked List – Concept and Need

A Linked List is a dynamic data structure where elements are stored in nodes. Each node contains data and a reference to the next node in the sequence.

Types of Linked Lists:

• Singly Linked List

• Doubly Linked List

• Circular Linked List

Advantages:

• Dynamic size

• Efficient insertion and deletion

Disadvantages:

• No random access

• Extra memory for references

## 8. Linked List – Custom Implementation

class Node {

int data;

Node next;

Node(int data) {

this.data = data;

this.next = null;

}

}

class LinkedList {

Node head;

void insert(int data) {

Node newNode = new Node(data);

if (head == null) {

head = newNode;

return;

}

Node temp = head;

while (temp.next != null) {

temp = temp.next;

}

temp.next = newNode;

}

void display() {

Node temp = head;

while (temp != null) {

System.out.print(temp.data + " ");

temp = temp.next;

}

}

}

## 9. LinkedList using Java Collections Framework

Java provides a built-in LinkedList class in java.util package which implements List and Deque interfaces.

Example:

import java.util.LinkedList;

class CollectionLinkedList {

public static void main(String[] args) {

LinkedList<Integer> list = new LinkedList<>();

list.add(10);

list.add(20);

list.add(30);

System.out.println(list);

}

}

## 10. Object-Oriented Programming Concepts

Object-Oriented Programming (OOP) is a programming paradigm based on objects and classes.

Core Principles:

• Encapsulation

• Inheritance

• Polymorphism

• Abstraction

## 11. Encapsulation

Encapsulation refers to binding data and methods together and restricting direct access to data.

class Student {

private int id;

public void setId(int id) {

this.id = id;

}

public int getId() {

return id;

}

}

## 12. Inheritance

Inheritance allows one class to acquire properties and behavior of another class.

class Parent {

void show() {

System.out.println("Parent class");

}

}

class Child extends Parent {

void display() {

System.out.println("Child class");

}

}

## 13. Polymorphism

Polymorphism allows methods to have multiple forms.

class Calculator {

int add(int a, int b) {

return a + b;

}

double add(double a, double b) {

return a + b;

}

}

## 14. Abstraction

Abstraction hides implementation details and shows only essential features.

abstract class Shape {

abstract void draw();

}

class Circle extends Shape {

void draw() {

System.out.println("Drawing Circle");

}

}

## 15. Java Memory Model

Java memory is divided mainly into two areas.

Stack Memory:

• Stores local variables and method calls

• Memory allocation and deallocation is automatic

Heap Memory:

• Stores objects and instance variables

• Managed by Garbage Collector

Understanding memory is crucial for performance and debugging.