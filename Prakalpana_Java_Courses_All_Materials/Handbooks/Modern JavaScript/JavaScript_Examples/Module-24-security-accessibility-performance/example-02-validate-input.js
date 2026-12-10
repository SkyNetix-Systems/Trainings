/**
 * SKYNETIX SYSTEMS LLP — MODULE 24
 * Topic: Security, Accessibility & Performance
 * Example 2: Validate input
 *
 * Concept: Safe text insertion, input validation, avoiding blocking work, debounce, semantic controls and performance habits.
 * What to notice: Validate type, range and format.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function isValidAge(value) {
 const age = Number(value);
 return Number.isInteger(age) && age >= 0 && age <= 120;
}
console.log(isValidAge('25'), isValidAge('-2'));

// Student practice: change one value or add one extra test case.
