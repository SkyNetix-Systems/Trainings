/**
 * SKYNETIX SYSTEMS LLP — MODULE 18
 * Topic: Asynchronous JavaScript: Callbacks, Promises & async/await
 * Example 1: Timer callback
 *
 * Concept: Timers, callbacks, Promise states, then/catch, async/await, Promise.all and Promise.allSettled.
 * What to notice: Output order: Start, End, Later.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

console.log('Start');
setTimeout(() => console.log('Later'), 500);
console.log('End');

// Student practice: change one value or add one extra test case.
