
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Javier Esteban de Celis    |
| Date         | 10/27/2025                 |
| Course       | Fall                       |
| Assignment # | 4                          |

# Assignment Overview

This assignment implements a software system that facilitates the integration between two different customer data access systems using the **Adapter Design Pattern**. The challenge involves connecting a legacy system that uses USB connections to read binary files with a new system that uses HTTPS connections and REST API calls.


# GitHub Repository Link:
https://github.com/JaviEst/cs-665-assignment-4

# Implementation Description

## Flexibility

The implementation demonstrates excellent flexibility through several design decisions:

### Interface-Based Design

- **CustomerDataHttps** and **CustomerDataUsb** interfaces allow for multiple implementations
- New systems can implement either interface without affecting existing code
- The adapter pattern enables seamless integration of incompatible systems


### Polymorphic Usage

- Client code can treat both new and adapted legacy systems uniformly through the `CustomerDataHttps` interface
- Easy to switch between different implementations at runtime
- Support for adding new adapter types without modifying existing client code


### Extensibility

- New customer data sources can be easily integrated by implementing the appropriate interface
- Additional adapters can be created for other legacy systems
- The pattern supports composition over inheritance, making it flexible for future changes


### Configuration Independence

- Each system maintains its own configuration and data access methods
- Systems operate independently, allowing for different deployment strategies
- Mock data can be easily replaced with real data sources without code changes


## Simplicity and Understandability

The implementation prioritizes clarity and maintainability:

### Clear Separation of Concerns
- **Model**: `Customer` class handles data representation
- **Interfaces**: Define clear contracts for different system types
- **Implementations**: Each system has its own focused implementation
- **Adapter**: Single responsibility of translating between interfaces


### Minimal Complexity
- Each class has a single, well-defined responsibility
- Simple method signatures with clear parameter types
- No complex inheritance hierarchies or deep nesting
- Straightforward error handling with null returns for invalid data

## Avoiding Duplication

The design effectively eliminates code duplication:

### Shared Data Model

- Single `Customer` class used across all systems
- Common data structure prevents duplication of customer fields


### Interface Contracts

- Common method signatures defined in interfaces prevent implementation drift
- Consistent behavior expectations across all implementations
- Shared documentation through interface comments


### Adapter Delegation

- Adapter doesn't duplicate legacy system logic - it delegates to existing implementation
- No reimplementation of data access logic


## Design Pattern

This implementation uses the **Adapter Pattern** (Structural Pattern):

### Pattern Components

1. **Target (`CustomerDataHttps`)**
   - Defines the interface expected by the client
   - Represents the new system's API (HTTPS/REST)
   - Provides `getCustomerViaHttps()` and `printCustomer()` methods

2. **Adaptee (`CustomerDataUsb` + `LegacyCustomerData`)**
   - The existing interface that needs adapting
   - Represents the legacy system's API (USB/Binary files)
   - Provides `getCustomerViaUsb()` and `printCustomer()` methods

3. **Adapter (`CustomerDataAdapter`)**
   - Implements the Target interface
   - Holds a reference to the Adaptee
   - Translates calls from Target interface to Adaptee interface

This pattern perfectly solves the assignment's core problem: enabling the new system's interface to work with the legacy system's API without modifying existing code.


# Run the Application
This time around neither a console nor a ui interface has been implemented. Therefore, the user can only run the tests for the delivery system.

To run the program you will first need to compile the code by running the following command:
```bash
mvn clean compile
```

Once the above is successfully ran, you can run the tests by running the following command:
```bash
mvn clean test
```


# Maven Commands

We'll use Apache Maven to compile and run this project. You'll need to install Apache Maven (https://maven.apache.org/) on your system. 

Apache Maven is a build automation tool and a project management tool for Java-based projects. Maven provides a standardized way to build, package, and deploy Java applications.

Maven uses a Project Object Model (POM) file to manage the build process and its dependencies. The POM file contains information about the project, such as its dependencies, the build configuration, and the plugins used for building and packaging the project.

Maven provides a centralized repository for storing and accessing dependencies, which makes it easier to manage the dependencies of a project. It also provides a standardized way to build and deploy projects, which helps to ensure that builds are consistent and repeatable.

Maven also integrates with other development tools, such as IDEs and continuous integration systems, making it easier to use as part of a development workflow.

Maven provides a large number of plugins for various tasks, such as compiling code, running tests, generating reports, and creating JAR files. This makes it a versatile tool that can be used for many different types of Java projects.

## Compile
Type on the command line: 

```bash
mvn clean compile
```



## JUnit Tests
JUnit is a popular testing framework for Java. JUnit tests are automated tests that are written to verify that the behavior of a piece of code is as expected.

In JUnit, tests are written as methods within a test class. Each test method tests a specific aspect of the code and is annotated with the @Test annotation. JUnit provides a range of assertions that can be used to verify the behavior of the code being tested.

JUnit tests are executed automatically and the results of the tests are reported. This allows developers to quickly and easily check if their code is working as expected, and make any necessary changes to fix any issues that are found.

The use of JUnit tests is an important part of Test-Driven Development (TDD), where tests are written before the code they are testing is written. This helps to ensure that the code is written in a way that is easily testable and that all required functionality is covered by tests.

JUnit tests can be run as part of a continuous integration pipeline, where tests are automatically run every time changes are made to the code. This helps to catch any issues as soon as they are introduced, reducing the need for manual testing and making it easier to ensure that the code is always in a releasable state.

To run, use the following command:
```bash
mvn clean test
```


## Spotbugs 

SpotBugs is a static code analysis tool for Java that detects potential bugs in your code. It is an open-source tool that can be used as a standalone application or integrated into development tools such as Eclipse, IntelliJ, and Gradle.

SpotBugs performs an analysis of the bytecode generated from your Java source code and reports on any potential problems or issues that it finds. This includes things like null pointer exceptions, resource leaks, misused collections, and other common bugs.

The tool uses data flow analysis to examine the behavior of the code and detect issues that might not be immediately obvious from just reading the source code. SpotBugs is able to identify a wide range of issues and can be customized to meet the needs of your specific project.

Using SpotBugs can help to improve the quality and reliability of your code by catching potential bugs early in the development process. This can save time and effort in the long run by reducing the need for debugging and fixing issues later in the development cycle. SpotBugs can also help to ensure that your code is secure by identifying potential security vulnerabilities.

Use the following command:

```bash
mvn spotbugs:gui 
```

For more info see 
https://spotbugs.readthedocs.io/en/latest/maven.html

SpotBugs https://spotbugs.github.io/ is the spiritual successor of FindBugs.


## Checkstyle 

Checkstyle is a development tool for checking Java source code against a set of coding standards. It is an open-source tool that can be integrated into various integrated development environments (IDEs), such as Eclipse and IntelliJ, as well as build tools like Maven and Gradle.

Checkstyle performs static code analysis, which means it examines the source code without executing it, and reports on any issues or violations of the coding standards defined in its configuration. This includes issues like code style, code indentation, naming conventions, code structure, and many others.

By using Checkstyle, developers can ensure that their code adheres to a consistent style and follows best practices, making it easier for other developers to read and maintain. It can also help to identify potential issues before the code is actually run, reducing the risk of runtime errors or unexpected behavior.

Checkstyle is highly configurable and can be customized to fit the needs of your team or organization. It supports a wide range of coding standards and can be integrated with other tools, such as code coverage and automated testing tools, to create a comprehensive and automated software development process.

The following command will generate a report in HTML format that you can open in a web browser. 

```bash
mvn checkstyle:checkstyle
```

The HTML page will be found at the following location:
`target/site/checkstyle.html`
