/**
 * SKYNETIX SYSTEMS LLP — MODULE 21
 * Topic: Classes & Object-Oriented JavaScript
 * Example 1: Define a class
 *
 * Concept: Classes, constructors, instances, methods, inheritance, super and static methods.
 * What to notice: constructor runs when new creates an instance.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

class Student {
 constructor(name) { this.name = name; }
 introduce() { return `I am ${this.name}`; }
}
const s = new Student('Asha');
console.log(s.introduce());

// Student practice: change one value or add one extra test case.
