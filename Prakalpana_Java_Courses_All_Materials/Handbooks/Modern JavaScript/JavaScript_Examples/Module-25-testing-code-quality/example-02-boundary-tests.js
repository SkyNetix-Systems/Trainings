/**
 * SKYNETIX SYSTEMS LLP — MODULE 25
 * Topic: Testing & Code Quality
 * Example 2: Boundary tests
 *
 * Concept: console.assert, normal and boundary tests, invalid input, pure functions and readable naming.
 * What to notice: Test values on both sides of a boundary.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function isAdult(age) { return age >= 18; }
console.assert(isAdult(18) === true);
console.assert(isAdult(17) === false);

// Student practice: change one value or add one extra test case.
