# Exercise 6: Library Management System (Queue & Set)

## Overview
This exercise implements a Library Management System utilizing Java's `Queue` and `Set` collections.

## Features
- `Set` is used to maintain a collection of unique books available in the library.
- `Queue` is used to manage a waitlist of book requests (FIFO).
- `Book` class overrides `equals` and `hashCode` to work seamlessly with the `Set`.
- Supports adding books, requesting books, and processing requests.

## Prerequisites
- Java 17
- Maven 3.6+

## How to Run
To compile and test the code, run the following Maven command from the root of this exercise:
```sh
mvn clean test
```
