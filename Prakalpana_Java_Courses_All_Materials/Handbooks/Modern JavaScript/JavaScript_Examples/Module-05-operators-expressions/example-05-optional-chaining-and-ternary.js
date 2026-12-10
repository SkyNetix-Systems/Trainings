/**
 * SKYNETIX SYSTEMS LLP — MODULE 05
 * Topic: Operators & Expressions
 * Example 5: Optional chaining and ternary
 *
 * Concept: Arithmetic, assignment, comparison, logical operators, short-circuiting, nullish coalescing and optional chaining.
 * What to notice: ?. safely reads optional properties.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const user = {};
console.log(user.profile?.email);
const age2 = 20;
console.log(age2 >= 18 ? 'Adult' : 'Minor');

// Student practice: change one value or add one extra test case.
