/**
 * SKYNETIX SYSTEMS LLP — MODULE 19
 * Topic: Fetch API & JSON
 * Example 2: Parse JSON
 *
 * Concept: JSON.stringify/parse, GET and POST requests, response.ok, HTTP methods and request error handling.
 * What to notice: JSON.parse converts valid JSON text into a value.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const raw = '{"name":"Asha","marks":90}';
const parsed = JSON.parse(raw);
console.log(parsed.name);

// Student practice: change one value or add one extra test case.
