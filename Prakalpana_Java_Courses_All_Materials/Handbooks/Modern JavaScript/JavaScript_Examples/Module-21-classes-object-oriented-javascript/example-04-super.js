/**
 * SKYNETIX SYSTEMS LLP — MODULE 21
 * Topic: Classes & Object-Oriented JavaScript
 * Example 4: super
 *
 * Concept: Classes, constructors, instances, methods, inheritance, super and static methods.
 * What to notice: Call super before using this in a derived constructor.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

class Person2 { constructor(name) { this.name = name; } }
class Teacher2 extends Person2 {
 constructor(name, subject) { super(name); this.subject = subject; }
}
console.log(new Teacher2('Ravi', 'JavaScript'));

// Student practice: change one value or add one extra test case.
