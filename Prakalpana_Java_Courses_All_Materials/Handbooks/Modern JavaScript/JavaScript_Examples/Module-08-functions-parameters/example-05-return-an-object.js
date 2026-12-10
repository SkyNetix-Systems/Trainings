/**
 * SKYNETIX SYSTEMS LLP — MODULE 08
 * Topic: Functions & Parameters
 * Example 5: Return an object
 *
 * Concept: Declarations, expressions, arrow functions, parameters, arguments, defaults, return values and pure functions.
 * What to notice: Return an object for several related results.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function getMinMax(numbers) {
 return { min: Math.min(...numbers), max: Math.max(...numbers) };
}
console.log(getMinMax([4, 9, 2]));

// Student practice: change one value or add one extra test case.
