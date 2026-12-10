/**
 * SKYNETIX SYSTEMS LLP — MODULE 09
 * Topic: Scope, Hoisting & Closures
 * Example 5: Hoisting example
 *
 * Concept: Global, function and block scope; lexical scope; closures; hoisting and temporal dead zone.
 * What to notice: Avoid depending on confusing hoisting behaviour.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

sayHello();
function sayHello() { console.log('Hello'); }
// let/const cannot be read before declaration

// Student practice: change one value or add one extra test case.
