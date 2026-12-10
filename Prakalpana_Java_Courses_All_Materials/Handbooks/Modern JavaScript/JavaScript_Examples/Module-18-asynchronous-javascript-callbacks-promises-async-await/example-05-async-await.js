/**
 * SKYNETIX SYSTEMS LLP — MODULE 18
 * Topic: Asynchronous JavaScript: Callbacks, Promises & async/await
 * Example 5: async / await
 *
 * Concept: Timers, callbacks, Promise states, then/catch, async/await, Promise.all and Promise.allSettled.
 * What to notice: await pauses this async function, not the whole browser.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

async function loadMessage() {
 try {
  const message = await Promise.resolve('Welcome');
  console.log(message);
 } catch (error) { console.error(error); }
}
loadMessage();

// Student practice: change one value or add one extra test case.
