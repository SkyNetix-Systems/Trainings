/**
 * SKYNETIX SYSTEMS LLP — MODULE 11
 * Topic: Arrays & Array Methods
 * Example 3: map
 *
 * Concept: Create and access arrays; push/pop; map, filter, find, reduce, some, every and sort.
 * What to notice: map transforms each item into a new array.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const prices = [10, 20, 30];
const taxed = prices.map(price => price * 1.18);
console.log(taxed);

// Student practice: change one value or add one extra test case.
