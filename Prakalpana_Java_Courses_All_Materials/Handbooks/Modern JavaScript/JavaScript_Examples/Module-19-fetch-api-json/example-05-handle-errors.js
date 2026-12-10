/**
 * SKYNETIX SYSTEMS LLP — MODULE 19
 * Topic: Fetch API & JSON
 * Example 5: Handle errors
 *
 * Concept: JSON.stringify/parse, GET and POST requests, response.ok, HTTP methods and request error handling.
 * What to notice: Handle network failures and non-2xx statuses.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

async function loadData() {
 try {
  const response = await fetch('/api/students');
  if (!response.ok) throw new Error('Could not load students');
  return await response.json();
 } catch (error) { console.error(error.message); }
}
loadData();

// Student practice: change one value or add one extra test case.
