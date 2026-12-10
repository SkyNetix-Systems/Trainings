/**
 * SKYNETIX SYSTEMS LLP — MODULE 18
 * Topic: Asynchronous JavaScript: Callbacks, Promises & async/await
 * Example 4: Handle rejection
 *
 * Concept: Timers, callbacks, Promise states, then/catch, async/await, Promise.all and Promise.allSettled.
 * What to notice: catch handles a rejected promise.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

Promise.reject(new Error('Network issue'))
 .catch(error => console.log(error.message));

// Student practice: change one value or add one extra test case.
