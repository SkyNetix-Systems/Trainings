/**
 * SKYNETIX SYSTEMS LLP — MODULE 12
 * Topic: Objects & Object Methods
 * Example 5: Object helpers and copy
 *
 * Concept: Object literals, dot/bracket access, update/delete, methods, keys, values, entries and shallow copies.
 * What to notice: Spread creates a shallow copy.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const user = { name: 'Asha', age: 20 };
console.log(Object.keys(user));
console.log(Object.values(user));
const copy = { ...user };

// Student practice: change one value or add one extra test case.
