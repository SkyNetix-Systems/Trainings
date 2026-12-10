/**
 * SKYNETIX SYSTEMS LLP — MODULE 09
 * Topic: Scope, Hoisting & Closures
 * Example 1: Block scope
 *
 * Concept: Global, function and block scope; lexical scope; closures; hoisting and temporal dead zone.
 * What to notice: let and const are block-scoped.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

if (true) { const message = 'Inside'; console.log(message); }
// message is not available here

// Student practice: change one value or add one extra test case.
