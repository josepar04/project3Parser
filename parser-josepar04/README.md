[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/WvC_Fd_H)
# ILOC Parser Spring 2026
![Marywood!](resources/marywood_logo.png)
Marywood CS342 ILOC Compiler written in Java CS342

# ILOC (Intermediate Language for Optimizing Compilers)

# Project 3: Parser
For this assignment, you will start with the Scanner that you built in project 2.  You will be adding your own code to validate the source grammar.  Upon successful validation that parser will generate the intermediate representation (IR) of the source code.

![ILOC!](resources/ILOC_grammar.png)

You will also provide errors for invalid syntax.  When errors of the scanner have been identified, you should provide the line and column that the exception occurred.

# Intermediate Representation (IR)
The results of our ILOC compiler will generate an Intermediate Representation (IR).  The IR will be optimized to be a binary file containing a boolean value indicating if there is an error and unsigned integers for: Line Number, OP Code with 3 operands.
![IR!](resources/ILOC_intermediate_representation.png)

# Resources
[Download Java 25](https://adoptium.net/temurin/releases/)

[Download git client](https://git-scm.com/install/)

[Download IntelliJ Student Pack](https://www.jetbrains.com/academy/student-pack/)
