/**
 * SKYNETIX SYSTEMS LLP — MODULE 17
 * Topic: Browser Events & Forms
 * Example 5: Validate form
 *
 * Concept: addEventListener, click and submit events, event object, preventDefault, input values and validation.
 * What to notice: Client-side validation improves UX; validate again on the server.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

document.querySelector('#emailForm').addEventListener('submit', event => {
 event.preventDefault();
 const value = document.querySelector('#emailInput').value.trim();
 document.querySelector('#formOutput').textContent = value.includes('@') ? 'Email looks valid' : 'Enter a valid email';
});

// Student practice: change one value or add one extra test case.
