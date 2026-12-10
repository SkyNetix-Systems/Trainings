/**
 * SKYNETIX SYSTEMS LLP — MODULE 25
 * Topic: Testing & Code Quality
 * Example 3: Invalid input
 *
 * Concept: console.assert, normal and boundary tests, invalid input, pure functions and readable naming.
 * What to notice: Test how functions behave with invalid values.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function divide(a, b) {
 if (b === 0) throw new Error('Zero divisor');
 return a / b;
}
try { console.log(divide(10, 0)); } catch (e) { console.log(e.message); }

// Student practice: change one value or add one extra test case.
