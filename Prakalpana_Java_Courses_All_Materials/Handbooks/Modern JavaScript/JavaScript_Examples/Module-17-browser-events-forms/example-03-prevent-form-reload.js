/**
 * SKYNETIX SYSTEMS LLP — MODULE 17
 * Topic: Browser Events & Forms
 * Example 3: Prevent form reload
 *
 * Concept: addEventListener, click and submit events, event object, preventDefault, input values and validation.
 * What to notice: preventDefault stops normal form submission.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

document.querySelector('#signupForm').addEventListener('submit', event => {
 event.preventDefault();
 document.querySelector('#formOutput').textContent = 'Form handled with JavaScript';
});

// Student practice: change one value or add one extra test case.
