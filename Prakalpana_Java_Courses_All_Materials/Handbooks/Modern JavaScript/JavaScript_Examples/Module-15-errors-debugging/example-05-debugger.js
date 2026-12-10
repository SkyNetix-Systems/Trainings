/**
 * SKYNETIX SYSTEMS LLP — MODULE 15
 * Topic: Errors & Debugging
 * Example 5: Debugger
 *
 * Concept: SyntaxError, ReferenceError, TypeError, RangeError, console tools, try/catch, throw and debugger.
 * What to notice: Open DevTools to pause and inspect variables.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function add(a, b) { debugger; return a + b; }
console.log(add(4, 5));

// Student practice: change one value or add one extra test case.
