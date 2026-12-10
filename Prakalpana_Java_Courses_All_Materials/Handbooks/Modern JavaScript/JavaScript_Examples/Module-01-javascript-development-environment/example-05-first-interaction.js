/**
 * SKYNETIX SYSTEMS LLP — MODULE 01
 * Topic: JavaScript & Development Environment
 * Example 5: First interaction
 *
 * Concept: How HTML, CSS and JavaScript work together; browser console; inline and external scripts; Node.js basics.
 * What to notice: Click the button in the lesson demo.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

document.querySelector('#demoButton').addEventListener('click', () => {
  document.querySelector('#demoOutput').textContent = 'JavaScript is working!';
});

// Student practice: change one value or add one extra test case.
