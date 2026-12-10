/**
 * SKYNETIX SYSTEMS LLP — MODULE 24
 * Topic: Security, Accessibility & Performance
 * Example 4: Debounce
 *
 * Concept: Safe text insertion, input validation, avoiding blocking work, debounce, semantic controls and performance habits.
 * What to notice: Debouncing waits until rapid events pause.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

let timer;
function onSearch(value) {
 clearTimeout(timer);
 timer = setTimeout(() => console.log('Search:', value), 300);
}
onSearch('ja'); onSearch('javascript');

// Student practice: change one value or add one extra test case.
