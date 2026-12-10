/**
 * SKYNETIX SYSTEMS LLP — MODULE 15
 * Topic: Errors & Debugging
 * Example 4: Validate input
 *
 * Concept: SyntaxError, ReferenceError, TypeError, RangeError, console tools, try/catch, throw and debugger.
 * What to notice: Validate assumptions at function boundaries.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function divide(a, b) {
 if (b === 0) throw new Error('Cannot divide by zero');
 return a / b;
}
console.log(divide(10, 2));

// Student practice: change one value or add one extra test case.
