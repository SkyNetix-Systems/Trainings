/**
 * SKYNETIX SYSTEMS LLP — MODULE 24
 * Topic: Security, Accessibility & Performance
 * Example 1: Safe text insertion
 *
 * Concept: Safe text insertion, input validation, avoiding blocking work, debounce, semantic controls and performance habits.
 * What to notice: Prefer textContent for untrusted text; avoid innerHTML.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const message = document.querySelector('#safeMessage');
message.textContent = '<img src=x onerror=alert(1)>';
console.log('User input shown as text, not HTML');

// Student practice: change one value or add one extra test case.
