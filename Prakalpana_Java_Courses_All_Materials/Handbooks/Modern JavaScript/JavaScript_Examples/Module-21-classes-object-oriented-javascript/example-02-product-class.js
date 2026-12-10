/**
 * SKYNETIX SYSTEMS LLP — MODULE 21
 * Topic: Classes & Object-Oriented JavaScript
 * Example 2: Product class
 *
 * Concept: Classes, constructors, instances, methods, inheritance, super and static methods.
 * What to notice: Each instance stores its own values.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

class Product {
 constructor(name, price) { this.name = name; this.price = price; }
 getLabel() { return `${this.name}: ₹${this.price}`; }
}
console.log(new Product('Notebook', 80).getLabel());

// Student practice: change one value or add one extra test case.
