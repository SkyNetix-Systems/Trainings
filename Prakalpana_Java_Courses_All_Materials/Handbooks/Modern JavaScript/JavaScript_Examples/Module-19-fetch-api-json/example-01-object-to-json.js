/**
 * SKYNETIX SYSTEMS LLP — MODULE 19
 * Topic: Fetch API & JSON
 * Example 1: Object to JSON
 *
 * Concept: JSON.stringify/parse, GET and POST requests, response.ok, HTTP methods and request error handling.
 * What to notice: JSON.stringify converts a JavaScript value into JSON text.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const studentData = { name: 'Asha', marks: 90 };
const jsonText = JSON.stringify(studentData);
console.log(jsonText);

// Student practice: change one value or add one extra test case.
