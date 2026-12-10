/**
 * SKYNETIX SYSTEMS LLP — MODULE 19
 * Topic: Fetch API & JSON
 * Example 3: GET request
 *
 * Concept: JSON.stringify/parse, GET and POST requests, response.ok, HTTP methods and request error handling.
 * What to notice: Check response.ok; fetch does not reject for every HTTP error status.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

async function getUsers() {
 const response = await fetch('https://jsonplaceholder.typicode.com/users');
 if (!response.ok) throw new Error(`HTTP ${response.status}`);
 const users = await response.json();
 console.log(users.map(user => user.name));
}
getUsers().catch(console.error);

// Student practice: change one value or add one extra test case.
