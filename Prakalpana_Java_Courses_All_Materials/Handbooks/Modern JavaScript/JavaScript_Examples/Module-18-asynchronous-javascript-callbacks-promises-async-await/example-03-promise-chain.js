/**
 * SKYNETIX SYSTEMS LLP — MODULE 18
 * Topic: Asynchronous JavaScript: Callbacks, Promises & async/await
 * Example 3: Promise chain
 *
 * Concept: Timers, callbacks, Promise states, then/catch, async/await, Promise.all and Promise.allSettled.
 * What to notice: Each then can pass a result to the next step.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

Promise.resolve(5)
 .then(value => value * 2)
 .then(value => console.log(value));

// Student practice: change one value or add one extra test case.
