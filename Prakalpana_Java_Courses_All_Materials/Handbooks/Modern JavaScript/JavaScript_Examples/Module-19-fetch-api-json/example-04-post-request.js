/**
 * SKYNETIX SYSTEMS LLP — MODULE 19
 * Topic: Fetch API & JSON
 * Example 4: POST request
 *
 * Concept: JSON.stringify/parse, GET and POST requests, response.ok, HTTP methods and request error handling.
 * What to notice: This practice API simulates creation; it does not permanently store a real post.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

async function createPost() {
 const response = await fetch('https://jsonplaceholder.typicode.com/posts', {
  method: 'POST', headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ title: 'Hello', body: 'Practice post', userId: 1 })
 });
 if (!response.ok) throw new Error('Request failed');
 console.log(await response.json());
}
createPost().catch(console.error);

// Student practice: change one value or add one extra test case.
