/**
 * SKYNETIX SYSTEMS LLP — MODULE 14
 * Topic: Map, Set & Useful Built-ins
 * Example 5: Date and Intl
 *
 * Concept: Map key-value collections, Set uniqueness, Math helpers, Date and Intl formatting.
 * What to notice: Date values involve time zones; Intl formats for a locale.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const now = new Date();
console.log(now.getFullYear());
console.log(now.toISOString());
console.log(new Intl.DateTimeFormat('en-IN').format(now));

// Student practice: change one value or add one extra test case.
