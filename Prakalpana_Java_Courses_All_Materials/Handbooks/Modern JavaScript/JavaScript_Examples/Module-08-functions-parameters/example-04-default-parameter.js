/**
 * SKYNETIX SYSTEMS LLP — MODULE 08
 * Topic: Functions & Parameters
 * Example 4: Default parameter
 *
 * Concept: Declarations, expressions, arrow functions, parameters, arguments, defaults, return values and pure functions.
 * What to notice: Defaults are used when the argument is missing or undefined.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function welcome(name = 'Student') { return `Welcome, ${name}`; }
console.log(welcome());

// Student practice: change one value or add one extra test case.
