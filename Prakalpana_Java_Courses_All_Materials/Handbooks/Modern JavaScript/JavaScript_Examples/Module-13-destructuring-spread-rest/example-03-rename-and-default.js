/**
 * SKYNETIX SYSTEMS LLP — MODULE 13
 * Topic: Destructuring, Spread & Rest
 * Example 3: Rename and default
 *
 * Concept: Unpack arrays and objects, rename values, defaults, spread collections and rest parameters.
 * What to notice: Rename a property and provide a fallback.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const profile = { name: 'Asha' };
const { name: displayName, city = 'Pune' } = profile;
console.log(displayName, city);

// Student practice: change one value or add one extra test case.
