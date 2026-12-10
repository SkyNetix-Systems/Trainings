/**
 * SKYNETIX SYSTEMS LLP — MODULE 09
 * Topic: Scope, Hoisting & Closures
 * Example 4: Closure counter
 *
 * Concept: Global, function and block scope; lexical scope; closures; hoisting and temporal dead zone.
 * What to notice: A closure remembers variables from its surrounding scope.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function makeCounter() {
 let count = 0;
 return () => ++count;
}
const next = makeCounter();
console.log(next(), next(), next());

// Student practice: change one value or add one extra test case.
