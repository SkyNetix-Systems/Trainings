/**
 * SKYNETIX SYSTEMS LLP — MODULE 09
 * Topic: Scope, Hoisting & Closures
 * Example 2: Function scope
 *
 * Concept: Global, function and block scope; lexical scope; closures; hoisting and temporal dead zone.
 * What to notice: Function-local values are not available outside.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function showSecret() { const secret = 'local'; console.log(secret); }
showSecret();

// Student practice: change one value or add one extra test case.
