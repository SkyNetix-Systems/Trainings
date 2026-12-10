/**
 * SKYNETIX SYSTEMS LLP — MODULE 24
 * Topic: Security, Accessibility & Performance
 * Example 5: Accessible button
 *
 * Concept: Safe text insertion, input validation, avoiding blocking work, debounce, semantic controls and performance habits.
 * What to notice: Use semantic controls and clear labels.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const button = document.createElement('button');
button.type = 'button';
button.textContent = 'Save';
document.querySelector('#accessibilityDemo').append(button);

// Student practice: change one value or add one extra test case.
