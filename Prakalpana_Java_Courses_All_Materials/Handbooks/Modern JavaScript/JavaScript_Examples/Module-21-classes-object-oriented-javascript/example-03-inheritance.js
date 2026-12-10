/**
 * SKYNETIX SYSTEMS LLP — MODULE 21
 * Topic: Classes & Object-Oriented JavaScript
 * Example 3: Inheritance
 *
 * Concept: Classes, constructors, instances, methods, inheritance, super and static methods.
 * What to notice: extends creates a subclass.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

class Person { speak() { return 'Hello'; } }
class Teacher extends Person {}
console.log(new Teacher().speak());

// Student practice: change one value or add one extra test case.
