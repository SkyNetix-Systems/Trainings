/**
 * SKYNETIX SYSTEMS LLP — MODULE 11
 * Topic: Arrays & Array Methods
 * Example 5: reduce and sort
 *
 * Concept: Create and access arrays; push/pop; map, filter, find, reduce, some, every and sort.
 * What to notice: reduce combines values; sort mutates the array it is called on.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const nums = [10, 20, 30];
console.log(nums.reduce((sum, n) => sum + n, 0));
console.log([...nums].sort((a, b) => b - a));

// Student practice: change one value or add one extra test case.
