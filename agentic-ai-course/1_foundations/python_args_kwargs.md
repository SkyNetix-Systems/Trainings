# Python `*args` and `**kwargs` --- A Beginner-Friendly Guide

## 1. What are `*args` and `**kwargs`?

In Python, `*` and `**` are operators that can unpack collections of
values when calling a function.

-   `*` unpacks an iterable (such as a list or tuple) into **positional
    arguments**.
-   `**` unpacks a dictionary into **keyword arguments**.

The names `args` and `kwargs` are conventions. You can use other
variable names, but these names make your code easier for other Python
developers to understand.

------------------------------------------------------------------------

## 2. First understand positional and keyword arguments

### Positional arguments

A positional argument is passed to a function based on its position.

``` python
def introduce(name, age):
    print(f"My name is {name} and I am {age} years old.")

introduce("Akhilesh", 53)
```

Output:

``` text
My name is Akhilesh and I am 53 years old.
```

Python assigns `"Akhilesh"` to `name` because it is the first argument,
and `53` to `age` because it is the second argument.

### Keyword arguments

A keyword argument is passed using the parameter name.

``` python
def introduce(name, age):
    print(f"My name is {name} and I am {age} years old.")

introduce(age=53, name="Akhilesh")
```

Output:

``` text
My name is Akhilesh and I am 53 years old.
```

Here, the order does not matter because each value is connected to a
parameter by name.

------------------------------------------------------------------------

## 3. The single asterisk: `*args`

Use `*` when you want to unpack a list or tuple into separate positional
arguments.

### Example 1: Without unpacking

``` python
def add(a, b, c):
    return a + b + c

numbers = [10, 20, 30]

# This passes the entire list as one argument.
# It does not pass 10, 20, and 30 separately.
# add(numbers)  # TypeError: the function expects 3 arguments
```

### Example 2: With unpacking

``` python
def add(a, b, c):
    return a + b + c

numbers = [10, 20, 30]

result = add(*numbers)

print(result)
```

Output:

``` text
60
```

What Python does behind the scenes:

``` python
add(*numbers)
```

is equivalent to:

``` python
add(10, 20, 30)
```

The `*` operator takes the items from the list and passes them as
separate positional arguments.

### Example 3: Unpacking a tuple

``` python
def show_product(name, price):
    print(f"Product: {name}")
    print(f"Price: ₹{price}")

product = ("Laptop", 65000)

show_product(*product)
```

Output:

``` text
Product: Laptop
Price: ₹65000
```

### Example 4: A function that accepts any number of positional arguments

You will also see `*args` in a function definition. In this case, Python
collects extra positional arguments into a tuple.

``` python
def add_all(*args):
    print("Received values:", args)
    print("Type:", type(args))
    return sum(args)

total = add_all(10, 20, 30, 40)

print("Total:", total)
```

Output:

``` text
Received values: (10, 20, 30, 40)
Type: <class 'tuple'>
Total: 100
```

**Important:** `*args` in a function definition collects values into a
tuple. `*values` in a function call unpacks values from an iterable.

------------------------------------------------------------------------

## 4. The double asterisk: `**kwargs`

Use `**` when you want to unpack a dictionary into separate keyword
arguments.

### Example 1: Without unpacking

``` python
def create_user(name, email):
    print("Name:", name)
    print("Email:", email)

user_details = {
    "name": "Akhilesh",
    "email": "akhilesh@example.com"
}

# create_user(user_details)  # Not the correct way to pass these two values
```

### Example 2: With unpacking

``` python
def create_user(name, email):
    print("Name:", name)
    print("Email:", email)

user_details = {
    "name": "Akhilesh",
    "email": "akhilesh@example.com"
}

create_user(**user_details)
```

Output:

``` text
Name: Akhilesh
Email: akhilesh@example.com
```

What Python does behind the scenes:

``` python
create_user(**user_details)
```

is equivalent to:

``` python
create_user(name="Akhilesh", email="akhilesh@example.com")
```

The dictionary keys must match the function's parameter names (unless
the function accepts arbitrary keyword arguments).

### Example 3: A function that accepts any number of keyword arguments

You will also see `**kwargs` in a function definition. Python collects
extra keyword arguments into a dictionary.

``` python
def display_profile(**kwargs):
    print("Profile details:", kwargs)

    for key, value in kwargs.items():
        print(f"{key}: {value}")

display_profile(
    name="Akhilesh",
    city="Pune",
    profession="Software Engineer"
)
```

Output:

``` text
Profile details: {
    'name': 'Akhilesh',
    'city': 'Pune',
    'profession': 'Software Engineer'
}
name: Akhilesh
city: Pune
profession: Software Engineer
```

**Important:** `**kwargs` in a function definition collects keyword
arguments into a dictionary. `**details` in a function call unpacks a
dictionary into keyword arguments.

------------------------------------------------------------------------

## 5. Difference between `*args` and `**kwargs`

  -----------------------------------------------------------------------
  Feature                 `*args`                 `**kwargs`
  ----------------------- ----------------------- -----------------------
  Operator                One asterisk (`*`)      Two asterisks (`**`)

  Common use in function  Collect extra           Collect extra keyword
  definition              positional arguments    arguments

  Collected data type     Tuple                   Dictionary

  Used in a function call List or tuple (more     Dictionary (mapping)
  to unpack               generally, an iterable) 

  Example                 `func(*values)`         `func(**details)`
  -----------------------------------------------------------------------

Quick memory tip:

-   `*` → values are passed by position.
-   `**` → values are passed by parameter name.

------------------------------------------------------------------------

## 6. Using both `*args` and `**kwargs` together

A function can accept both types of extra arguments.

``` python
def show_details(*args, **kwargs):
    print("Positional arguments:", args)
    print("Keyword arguments:", kwargs)

show_details(
    "Akhilesh",
    "Pune",
    age=53,
    profession="Software Engineer"
)
```

Output:

``` text
Positional arguments: ('Akhilesh', 'Pune')
Keyword arguments: {'age': 53, 'profession': 'Software Engineer'}
```

Here:

-   `"Akhilesh"` and `"Pune"` are collected in the `args` tuple.
-   `age=53` and `profession="Software Engineer"` are collected in the
    `kwargs` dictionary.

------------------------------------------------------------------------

## 7. How `**arguments` works in an Agentic AI project

This is especially useful when an AI model requests a tool call.

Imagine that your AI assistant asks your Python application to save a
visitor's email address. The model may return the function arguments as
JSON:

``` json
{
    "email": "akhilesh@example.com"
}
```

### Step 1: Convert JSON into a Python dictionary

``` python
import json

# Example JSON string returned as the tool-call arguments.
arguments_json = '{"email": "akhilesh@example.com"}'

# Convert the JSON string into a Python dictionary.
arguments = json.loads(arguments_json)

print(arguments)
print(type(arguments))
```

Output:

``` text
{'email': 'akhilesh@example.com'}
<class 'dict'>
```

### Step 2: Define the Python function

``` python
def record_email(email):
    with open("emails.txt", "a", encoding="utf-8") as file:
        file.write(email.strip() + "\n")

    return "The email address has been saved."
```

### Step 3: Pass the dictionary using `**`

``` python
result = record_email(**arguments)

print(result)
```

This:

``` python
record_email(**arguments)
```

is equivalent to:

``` python
record_email(email="akhilesh@example.com")
```

The `**` operator unpacks the dictionary and passes its key-value pair
as a named function argument.

### Step 4: Understand the complete flow

1.  The user asks the AI assistant to save an email address.
2.  The AI model decides to request the `record_email` tool.
3.  The model supplies the tool arguments in JSON format.
4.  `json.loads()` converts the JSON string into a Python dictionary.
5.  `record_email(**arguments)` unpacks the dictionary into keyword
    arguments.
6.  Python executes `record_email()` and saves the email.
7.  Your application sends the function result back to the AI model.

**Key point:** The AI model requests the tool call. Your Python
application is responsible for validating the request and executing the
actual Python function.

For real applications, validate the email and the tool arguments before
saving anything. Do not execute arbitrary function names supplied by a
model; use an allowlist of tools your application explicitly supports.

------------------------------------------------------------------------

## 8. Common mistakes

### Mistake 1: Using `*` with a dictionary when you intend keyword arguments

``` python
details = {"name": "Akhilesh", "age": 53}

# This passes the dictionary's keys as positional arguments.
# It does not pass name="Akhilesh" and age=53.
# use **details for keyword arguments.
```

Correct:

``` python
def show_person(name, age):
    print(name, age)

show_person(**details)
```

### Mistake 2: Dictionary keys do not match parameter names

``` python
def greet(name):
    print("Hello", name)

details = {"username": "Akhilesh"}

# greet(**details)  # TypeError: unexpected keyword argument 'username'
```

Correct:

``` python
details = {"name": "Akhilesh"}
greet(**details)
```

### Mistake 3: The number of unpacked values does not match the function parameters

``` python
def add(a, b):
    return a + b

numbers = [10, 20, 30]

# add(*numbers)  # TypeError: too many positional arguments
```

The function accepts two values, but the list contains three.

------------------------------------------------------------------------

## 9. Practice exercises

Try these exercises before looking at the answers.

### Exercise 1: List unpacking

What will this code print?

``` python
def multiply(a, b):
    return a * b

values = [5, 4]

print(multiply(*values))
```

### Exercise 2: Dictionary unpacking

What will this code print?

``` python
def student(name, city):
    print(f"{name} lives in {city}")

details = {
    "name": "Akhilesh",
    "city": "Pune"
}

student(**details)
```

### Exercise 3: Understanding `*args`

What is the data type of `args` in this example?

``` python
def display(*args):
    print(type(args))

display(10, 20, 30)
```

### Exercise 4: Understanding `**kwargs`

What is the data type of `kwargs` in this example?

``` python
def display(**kwargs):
    print(type(kwargs))

display(name="Akhilesh", city="Pune")
```

### Exercise 5: Agentic AI application

Given this dictionary:

``` python
arguments = {
    "email": "student@example.com"
}
```

And this function:

``` python
def save_email(email):
    print("Saving:", email)
```

Write the function call using dictionary unpacking.

------------------------------------------------------------------------

## 10. Exercise answers

```{=html}
<details>
```
```{=html}
<summary>
```
Exercise 1 answer
```{=html}
</summary>
```
``` text
20
```

The list is unpacked into two positional arguments: `multiply(5, 4)`.

```{=html}
</details>
```
```{=html}
<details>
```
```{=html}
<summary>
```
Exercise 2 answer
```{=html}
</summary>
```
``` text
Akhilesh lives in Pune
```

The dictionary is unpacked into keyword arguments matching the function
parameters.

```{=html}
</details>
```
```{=html}
<details>
```
```{=html}
<summary>
```
Exercise 3 answer
```{=html}
</summary>
```
``` text
<class 'tuple'>
```

`*args` collects extra positional arguments into a tuple.

```{=html}
</details>
```
```{=html}
<details>
```
```{=html}
<summary>
```
Exercise 4 answer
```{=html}
</summary>
```
``` text
<class 'dict'>
```

`**kwargs` collects extra keyword arguments into a dictionary.

```{=html}
</details>
```
```{=html}
<details>
```
```{=html}
<summary>
```
Exercise 5 answer
```{=html}
</summary>
```
``` python
save_email(**arguments)
```

This is equivalent to:

``` python
save_email(email="student@example.com")
```

```{=html}
</details>
```

------------------------------------------------------------------------

## 11. Final summary

  ---------------------------------------------------------------------------------
  Syntax                  What it does            Example
  ----------------------- ----------------------- ---------------------------------
  `*values`               Unpacks an iterable     `add(*[10, 20])`
                          into positional         
                          arguments               

  `**details`             Unpacks a dictionary    `greet(**{"name": "Akhilesh"})`
                          into keyword arguments  

  `*args` in a function   Collects extra          `def func(*args):`
  definition              positional arguments    
                          into a tuple            

  `**kwargs` in a         Collects extra keyword  `def func(**kwargs):`
  function definition     arguments into a        
                          dictionary              
  ---------------------------------------------------------------------------------

### The one thing to remember

**One `*` works with positional arguments. Two `**` work with keyword
arguments.**

These concepts are important in Python because they are widely used in
function design, API integrations, automation, and Agentic AI tool
calling.
