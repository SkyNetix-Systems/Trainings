/**
 * SKYNETIX SYSTEMS LLP — MODULE 18
 * Topic: Asynchronous JavaScript: Callbacks, Promises & async/await
 * Example 2: Promise
 *
 * Concept: Timers, callbacks, Promise states, then/catch, async/await, Promise.all and Promise.allSettled.
 * What to notice: A Promise represents a future result.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const result = Promise.resolve('Done');
result.then(value => console.log(value));

// Student practice: change one value or add one extra test case.
