/**
 * SKYNETIX SYSTEMS LLP — MODULE 09
 * Topic: Scope, Hoisting & Closures
 * Example 3: Outer scope
 *
 * Concept: Global, function and block scope; lexical scope; closures; hoisting and temporal dead zone.
 * What to notice: Inner functions can read outer-scope values.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const appName = 'Student Portal';
function printName() { console.log(appName); }
printName();

// Student practice: change one value or add one extra test case.
