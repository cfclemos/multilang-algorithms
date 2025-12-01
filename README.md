# Algorithms and Data Structures - Academic Implementations

This repository contains a collection of algorithms, data structures, and numerical methods implementations developed during the Data Structure (DS), Object-Oriented Programming (OOP) and Numerical Calculus studies/courses.

The code is organized by programming language and topic, ranging from basic data structures in C to iterative methods for solving systems and equations in Python and Java.

## 📂 Repository Structure

### 1. Data Structures in C

Fundamental implementations of data structures with their respective main operations.

* **Trees:**

    * `arvore.c` / `arvore.h`: Binary Tree implementation with insertion, removal, search, and traversals (pre-order, in-order, post-order).

    * `arvoreavl.c` / `arvoreavl.h`: Structure for AVL Tree (balanced).

* **Lists:**

    * `lista.c` / `lista.h`: Singly linked list with insertion and removal.

    * `listaDuplamente.c` / `listaDuplamente.h`: Doubly linked list allowing bidirectional navigation.

    * `generalizada.c`: Implementation of generalized lists.

* **Queues and Stacks:**

    * `fila.c` / `fila.h`: Circular queue implemented with an array.

    * `pilha.c` / `pilha.h`: Stack with dynamic allocation.

* **Search:**

    * `busca.c` / `busca.h`: Search and manipulation algorithms in binary search trees.

---

### 2. Logic Exercises in Java

A series of introductory exercises focused on programming logic and Java syntax.

* **Mathematical Calculations:**

    * `Java1.java`: Square root calculation (Babylonian Method).

    * `Java2.java`: Solving quadratic equations with delta calculation.

    * `Java5.java`: Finding the smallest prime number below a given value.

    * `Java6.java`: Reading numbers and identifying the maximum and minimum values.

* **Patterns and Control Structures:**

    * `Java3.java`: Printing a left-aligned asterisk tree.

    * `Java4.java`: Printing a right-aligned asterisk tree.

* **Numerical Methods (Java):**

    * `Java7.java`: Implementation of the Bisection Method.

    * `Java8.java`: Implementation of the Newton-Raphson Method.

---

### 3. Numerical Calculus in Python

Notebooks and scripts for solving equations and linear systems.

#### Notebooks (.ipynb)

* **Zeros of Functions:**

    * `01- Zeros - Bissecao.ipynb`: Bisection Method.

    * `02- Zeros - Posicao Falsa.ipynb`: False Position Method.

    * `03- Zeros - Newton-Raphson.ipynb`: Newton-Raphson Method.

    * `04- Zeros - Secante.ipynb`: Secant Method.

    * `05- Zeros - Newton Polinomios.ipynb`: Newton's Method optimized for polynomials.

* **Linear Systems (Direct Methods):**

    * `06- Gauss - Eliminacao.ipynb`: Gaussian Elimination.

    * `07- Gauss - Determinante e Pivotacao.ipynb`: Determinant calculation with pivoting.

    * `08- Jordan - Gauss-Jordan.ipynb`: Gauss-Jordan Method.

    * `09- Fatoracao LU.ipynb`: LU Decomposition.

* **Linear Systems (Iterative Methods):**

    * `10- Jacobi - Gauss-Jacobi.ipynb`: Gauss-Jacobi Method.

    * `11- Seidel - Gauss-Siedel.ipynb`: Gauss-Seidel Method.

#### Scripts (.py)

Python versions of the logic and numerical methods exercises.

* `code1.py`: Square root (Babylonian Method).

* `code2.py`: Quadratic equation.

* `code3.py` / `code4.py`: Asterisk patterns.

* `code5.py`: Prime numbers.

* `code6.py`: Max and min values.

* `code7.py`: Bisection Method.

* `code8.py`: Newton-Raphson Method.

---

## 🛠️ How to Run


* **C:** Compile the `.c` files with a compiler like `gcc` (e.g., `gcc main.c arvore.c -o arvore`).

* **Java:** Compile and run the `.java` files with the JDK (e.g., `javac Java1.java && java Java1`).

* **Python:**

    * Scripts: Run directly with the interpreter (e.g., `python code1.py`).

    * Notebooks: Open using Jupyter Notebook, JupyterLab, or Google Colab.

## 👤 Author

- Carlos Filipe de Castro Lemos