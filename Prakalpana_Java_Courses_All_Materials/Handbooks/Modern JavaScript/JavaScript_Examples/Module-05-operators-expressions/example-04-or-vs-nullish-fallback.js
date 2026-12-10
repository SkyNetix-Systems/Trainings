/**
 * SKYNETIX SYSTEMS LLP — MODULE 05
 * Topic: Operators & Expressions
 * Example 4: OR vs nullish fallback
 *
 * Concept: Arithmetic, assignment, comparison, logical operators, short-circuiting, nullish coalescing and optional chaining.
 * What to notice: || falls back on any falsy value; ?? only on null/undefined.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const name = '';
const volume = 0;
console.log(name || 'Guest');
console.log(volume ?? 50);

// Student practice: change one value or add one extra test case.
