# Java-to-Python Complete Concept Guide

A practical reference for Java developers learning Python.

> The comparisons below are learning analogies. Java and Python have
> different language, runtime, import, and packaging rules.

## 1. The big picture

-   **Class:** defines a type of object and its behavior.
-   **Module:** a Python source file (`.py`) that can contain classes,
    functions, variables, and executable statements.
-   **Package:** organizes related modules, usually in a directory.
-   **Library:** reusable functionality that an application can use. It
    may contain one or many modules and packages.
-   **Distribution:** the installable unit delivered to users, commonly
    installed with `pip`. It may contain one or more import packages.

### Java-to-Python comparison

  --------------------------------------------------------------------------------
  Java                    Closest Python concept         Important note
  ----------------------- ------------------------------ -------------------------
  Java class              Python class                   Similar purpose; language
                                                         details differ.

  `.java` source file     `.py` module                   A Python module can
                                                         contain several classes,
                                                         functions, and
                                                         variables---or none of
                                                         those classes.

  Java package            Python package                 Both organize code, but
                                                         their loading and naming
                                                         rules differ.

  JAR                     Python distribution/library    A JAR is a Java archive;
                                                         Python distributions
                                                         commonly use wheel or
                                                         source-archive formats.

  Maven / Gradle          `pip` plus Python build tools  `pip` installs packages;
                                                         Maven and Gradle provide
                                                         broader build workflows.

  Maven Central           PyPI                           Public package
                                                         repositories in their
                                                         respective ecosystems.

  `pom.xml`               `pyproject.toml`               A useful analogy for
                                                         project
                                                         metadata/configuration,
                                                         not an exact equivalent.

  Java `import`           Python `import`                Both make names
                                                         available, but resolution
                                                         rules differ.

  Java `main()`           `if __name__ == "__main__":`   Common Python
                                                         script-entry pattern, not
                                                         an exact equivalent.

  Java interface          `typing.Protocol` or `abc.ABC` Protocol supports
                                                         structural typing; ABC
                                                         supports abstract base
                                                         classes.

  Abstract class          `abc.ABC`                      A useful analogy.

  Java annotation         Python decorator               Different mechanisms,
                                                         despite some overlapping
                                                         uses.

  `ArrayList`             `list`                         Dynamic sequence; can
                                                         hold mixed types.

  `HashMap`               `dict`                         Key-value mapping.

  `HashSet`               `set`                          Collection of unique
                                                         elements.

  `null`                  `None`                         Both represent absence of
                                                         a value, with different
                                                         typing semantics.

  `try/catch`             `try/except`                   Python uses `except`.
  --------------------------------------------------------------------------------

**Important correction:** Java class ≠ Python module. A Python class is
a class; a Python module is a `.py` file that can contain one or more
classes, functions, constants, or other code.

## 2. Python class

A class is a blueprint for creating objects.

``` python
class Student:
    def __init__(self, name, age):
        self.name = name
        self.age = age

    def introduce(self):
        print(f"My name is {self.name} and I am {self.age} years old.")


student = Student("Amit", 21)
student.introduce()
```

Output:

``` text
My name is Amit and I am 21 years old.
```

Similar Java code:

``` java
public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void introduce() {
        System.out.println("My name is " + name + " and I am " + age + " years old.");
    }

    public static void main(String[] args) {
        Student student = new Student("Amit", 21);
        student.introduce();
    }
}
```

Key differences: - Python uses indentation to define blocks. - `self`
refers to the current instance and is written explicitly as the first
parameter of an instance method. - `__init__()` initializes instance
attributes. - Python does not require every variable to have a declared
type. - Python object creation and initialization are distinct;
`__new__()` creates the instance and `__init__()` initializes it.

## 3. Python module

A **module is a Python file ending in `.py`**. It can contain classes,
functions, variables, imports, and executable statements.

Example structure:

``` text
student_app/
    main.py
    student.py
```

`student.py`:

``` python
class Student:
    def __init__(self, name, age):
        self.name = name
        self.age = age

    def display(self):
        print(f"Name: {self.name}")
        print(f"Age: {self.age}")


def create_student(name, age):
    return Student(name, age)


DEFAULT_COURSE = "Python"
```

`main.py`:

``` python
from student import Student, create_student, DEFAULT_COURSE

student = Student("Amit", 21)
student.display()

another_student = create_student("Neha", 22)
another_student.display()

print("Default course:", DEFAULT_COURSE)
```

Run from the `student_app` directory:

``` bash
python main.py
```

A module does not need a class. For example, `calculator.py` can contain
only functions:

``` python
def add(a, b):
    return a + b


def subtract(a, b):
    return a - b
```

Import the whole module:

``` python
import calculator

print(calculator.add(10, 20))
```

Import one function:

``` python
from calculator import add

print(add(10, 20))
```

Use an alias:

``` python
import calculator as calc

print(calc.add(10, 20))
```

## 4. Python package

A **package** organizes related modules in a directory hierarchy.

``` text
student_app/
    main.py
    school/
        __init__.py
        student.py
        course.py
        fees.py
```

Here, `school` is the package; `student.py`, `course.py`, and `fees.py`
are modules inside it.

`school/student.py`:

``` python
class Student:
    def __init__(self, name):
        self.name = name

    def display(self):
        print("Student:", self.name)
```

`school/course.py`:

``` python
class Course:
    def __init__(self, course_name):
        self.course_name = course_name

    def display(self):
        print("Course:", self.course_name)
```

`main.py`:

``` python
from school.student import Student
from school.course import Course

student = Student("Amit")
course = Course("Python")

student.display()
course.display()
```

Run:

``` bash
python main.py
```

Packages help group related code, create namespaces, avoid huge files,
and make applications easier to maintain.

## 5. What is `__init__.py`?

`__init__.py` is a special file commonly placed inside a package
directory. It can: - Mark a directory as a regular Python package. - Run
package initialization code when the package is imported. - Expose
selected classes or functions at package level. - Define package-level
variables.

Modern Python also supports **namespace packages** without
`__init__.py`; nevertheless, the file remains common and useful for
ordinary application packages.

An empty file is valid:

``` python
# school/__init__.py
```

Then import directly from modules:

``` python
from school.student import Student
from school.course import Course
```

Or expose names from the package initializer.

`school/__init__.py`:

``` python
from .student import Student
from .course import Course
```

Now application code can write:

``` python
from school import Student, Course

student = Student("Amit")
course = Course("Python")
```

The dot in `.student` is a relative import from the current package.

### `__init__.py` versus `__init__()`

These are different:

  -----------------------------------------------------------------------
  Name                                Meaning
  ----------------------------------- -----------------------------------
  `__init__.py`                       A file commonly used to initialize
                                      a package and expose package-level
                                      names.

  `__init__()`                        A special method that initializes a
                                      newly created class instance.
  -----------------------------------------------------------------------

Example method:

``` python
class Student:
    def __init__(self, name):
        self.name = name
```

Example file content:

``` python
# school/__init__.py
from .student import Student
```

## 6. What is a library?

A **library** is reusable code that provides functionality to other
programs. It may consist of one module, multiple modules, or multiple
packages.

Examples: - `math`: standard-library module for mathematical
functions. - `datetime`: standard-library module for dates and times. -
`requests`: third-party library commonly used for HTTP requests. -
`pandas`: third-party library for data analysis. - `numpy`: third-party
library for numerical computing.

Standard-library example:

``` python
import math

print(math.sqrt(25))
print(math.pi)
```

`math` is included with Python; it does not need a separate
`pip install`.

Third-party example:

``` bash
python -m pip install requests
```

Then use it:

``` python
import requests

response = requests.get("https://httpbin.org/get", timeout=10)
print("Status:", response.status_code)
print("Response:", response.json())
```

A JAR is a Java archive. A Python library is reusable functionality; its
installable distribution may be delivered as a wheel or source archive.
So "JAR ≈ Python library/distribution" is only a broad learning analogy.

## 7. What is `pip`?

`pip` is the standard package installer commonly used to install Python
distributions from package indexes such as PyPI.

Install:

``` bash
python -m pip install requests
```

List installed packages:

``` bash
python -m pip list
```

Show package details:

``` bash
python -m pip show requests
```

Upgrade:

``` bash
python -m pip install --upgrade requests
```

Uninstall:

``` bash
python -m pip uninstall requests
```

Maven and Gradle are broader build/dependency tools. `pip` mainly
installs Python distributions; other Python tools can manage builds,
lock files, and project workflows.

## 8. What is PyPI?

**PyPI** means Python Package Index. It is a public repository where
developers publish Python distributions.

Website: https://pypi.org/

Example project: https://pypi.org/project/requests/

Typical workflow: 1. Find a distribution on PyPI. 2. Install it using
`pip`. 3. Import its module in Python. 4. Use its classes and functions.

The distribution name used for installation and the import name used in
code often match, but not always.

## 9. Install versus import

These are separate operations.

Install the distribution into the selected Python environment:

``` bash
python -m pip install requests
```

Import the module in your code:

``` python
import requests
```

In simple terms: - `pip install` makes the package available in the
environment. - `import` makes module names available to the running
program.

## 10. What is `pyproject.toml`?

`pyproject.toml` is a standard configuration file used by modern Python
projects. Depending on the tools, it can contain project metadata,
build-system configuration, dependencies, and tool settings.

Example:

``` toml
[project]
name = "student-management"
version = "1.0.0"
description = "A simple student management application"
requires-python = ">=3.10"
dependencies = [
    "requests>=2.31"
]
```

It is often compared with `pom.xml`, but the files have different
schemas and responsibilities.

### What is `requirements.txt`?

It commonly lists dependencies to install:

``` text
requests==2.32.3
```

Install them with:

``` bash
python -m pip install -r requirements.txt
```

A requirements file is often used to record or reproduce dependencies;
it is not a complete replacement for all `pyproject.toml` capabilities.

## 11. Virtual environments

A virtual environment isolates the packages used by a project and helps
avoid dependency conflicts between projects.

Create one:

Windows:

``` bash
python -m venv .venv
```

macOS/Linux:

``` bash
python3 -m venv .venv
```

Activate it:

Windows Command Prompt:

``` bat
.venv\Scripts\activate
```

Windows PowerShell:

``` powershell
.venv\Scripts\Activate.ps1
```

macOS/Linux:

``` bash
source .venv/bin/activate
```

Install a dependency inside it:

``` bash
python -m pip install requests
```

Check the Python executable:

Windows:

``` bat
where python
```

macOS/Linux:

``` bash
which python
```

Deactivate:

``` bash
deactivate
```

A virtual environment is not exactly the same as a Java classpath or
Maven local repository. It is an isolated project-specific Python
environment.

## 12. Common import forms

Import a module:

``` python
import math
print(math.sqrt(16))
```

Import a name:

``` python
from math import sqrt
print(sqrt(16))
```

Use an alias:

``` python
import math as m
print(m.sqrt(16))
```

Import from a package module:

``` python
from school.student import Student
student = Student("Amit")
```

Relative import from within a package:

``` python
from .student import Student
```

Relative imports are normally used by modules running as part of a
package.

## 13. `if __name__ == "__main__":`

Python modules have a special variable named `__name__`.

-   When a file is run directly, `__name__` is set to `"__main__"`.
-   When it is imported, `__name__` is normally set to the module's
    name.

Example:

``` python
def main():
    print("Application started")


if __name__ == "__main__":
    main()
```

This lets a file be both importable and directly executable.

`calculator.py`:

``` python
def add(a, b):
    return a + b


def main():
    print(add(10, 20))


if __name__ == "__main__":
    main()
```

Run directly:

``` bash
python calculator.py
```

Import from another file:

``` python
import calculator

print(calculator.add(5, 7))
```

Importing `calculator` does not run the guarded `main()` block.

## 14. Complete mini project

Project structure:

``` text
student_management/
    main.py
    school/
        __init__.py
        student.py
        course.py
```

`school/student.py`:

``` python
class Student:
    def __init__(self, student_id, name):
        self.student_id = student_id
        self.name = name

    def display(self):
        print(f"ID: {self.student_id}")
        print(f"Name: {self.name}")
```

`school/course.py`:

``` python
class Course:
    def __init__(self, course_id, course_name):
        self.course_id = course_id
        self.course_name = course_name

    def display(self):
        print(f"Course ID: {self.course_id}")
        print(f"Course: {self.course_name}")
```

`school/__init__.py`:

``` python
from .student import Student
from .course import Course
```

`main.py`:

``` python
from school import Student, Course


def main():
    student = Student(101, "Amit")
    course = Course(501, "Python Programming")

    print("STUDENT DETAILS")
    student.display()

    print("\nCOURSE DETAILS")
    course.display()


if __name__ == "__main__":
    main()
```

Run from the `student_management` directory:

``` bash
python main.py
```

Output:

``` text
STUDENT DETAILS
ID: 101
Name: Amit

COURSE DETAILS
Course ID: 501
Course: Python Programming
```

Understand each part:

  Item                           Meaning
  ------------------------------ -----------------------------------------------
  `student_management/`          Project directory
  `main.py`                      Main application module
  `school/`                      Package directory
  `school/student.py`            Module containing `Student`
  `school/course.py`             Module containing `Course`
  `school/__init__.py`           Package initializer and public import surface
  `Student`                      Python class
  `Course`                       Python class
  `from school import Student`   Imports a name exposed by the package

## 15. Common beginner mistakes

1.  **"Java class equals Python module."** Not exactly. A module is a
    `.py` file; it may contain multiple classes or no classes.
2.  **"Package and library are the same."** A package organizes modules;
    a library is reusable functionality. Everyday usage sometimes
    overlaps.
3.  **"`__init__.py` is a constructor."** No. It is a file. `__init__()`
    is an instance initialization method.
4.  **"`pip install` and `import` are the same."** No. One installs a
    distribution; the other imports module names in code.
5.  **Installing everything globally.** Prefer a virtual environment for
    each project.
6.  **Assuming install and import names always match.** They often do,
    but not always; consult package documentation.

## 16. Quick revision sheet

  Term                  Simple meaning
  --------------------- ---------------------------------------------------------
  Class                 Blueprint for objects
  Object                Instance of a class
  Module                A `.py` file
  Package               Directory structure organizing modules
  `__init__.py`         Common package initializer file
  `__init__()`          Instance initialization method
  Library               Reusable code
  Distribution          Installable software unit
  `pip`                 Python package installer
  PyPI                  Public Python package repository
  `import`              Load/access module names in code
  `pyproject.toml`      Project/build/tool configuration file
  `requirements.txt`    Common dependency list
  Virtual environment   Isolated project-specific Python environment
  `__name__`            Special module variable
  `__main__`            Name used when a module is executed as the main program

## 17. The safest mental model

``` text
Java                                  Python
---------------------------------------------------------
Class                                 Class
.java source file                     .py module
Java package                          Python package
JAR / dependency                      Python distribution / library
Maven Central                         PyPI
Maven / Gradle                        pip (for package installation)
pom.xml                               pyproject.toml (rough analogy)
import                                import
main() entry point                    if __name__ == "__main__"
```

Teach students these eight points:

1.  A **class** defines objects.
2.  A **module** is a Python file that groups code.
3.  A **package** groups related modules.
4.  A **library** is reusable functionality.
5.  A **distribution** is an installable unit.
6.  **pip** installs distributions into a Python environment.
7.  **import** lets a Python program use code from modules.
8.  **`__init__.py`** can initialize a package and expose convenient
    imports.

If students understand these eight points, they have a strong foundation
for reading and organizing real Python projects.
