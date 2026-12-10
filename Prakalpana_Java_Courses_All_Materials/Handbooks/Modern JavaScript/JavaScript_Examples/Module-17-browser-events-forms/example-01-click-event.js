/**
 * SKYNETIX SYSTEMS LLP — MODULE 17
 * Topic: Browser Events & Forms
 * Example 1: Click event
 *
 * Concept: addEventListener, click and submit events, event object, preventDefault, input values and validation.
 * What to notice: Use a real button for actions.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

document.querySelector('#saveBtn').addEventListener('click', () => {
 document.querySelector('#eventOutput').textContent = 'Button clicked!';
});

// Student practice: change one value or add one extra test case.
