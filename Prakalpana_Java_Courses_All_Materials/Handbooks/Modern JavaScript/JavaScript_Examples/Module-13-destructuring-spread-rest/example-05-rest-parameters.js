/**
 * SKYNETIX SYSTEMS LLP — MODULE 13
 * Topic: Destructuring, Spread & Rest
 * Example 5: Rest parameters
 *
 * Concept: Unpack arrays and objects, rename values, defaults, spread collections and rest parameters.
 * What to notice: Rest collects remaining arguments into an array.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function total(...values) { return values.reduce((sum, n) => sum + n, 0); }
console.log(total(2, 3, 4));

// Student practice: change one value or add one extra test case.
