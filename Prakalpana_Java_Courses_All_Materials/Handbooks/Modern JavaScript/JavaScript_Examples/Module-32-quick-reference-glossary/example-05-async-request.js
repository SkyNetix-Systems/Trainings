/**
 * SKYNETIX SYSTEMS LLP — MODULE 32
 * Topic: Quick Reference & Glossary
 * Example 5: Async request
 *
 * Concept: Core syntax, common terminology, MDN references and final learning advice.
 * What to notice: Check HTTP status and handle failures.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

async function getData(url) {
 const response = await fetch(url);
 if (!response.ok) throw new Error('Request failed');
 return response.json();
}
getData('https://jsonplaceholder.typicode.com/todos/1').then(console.log).catch(console.error);

// Student practice: change one value or add one extra test case.
