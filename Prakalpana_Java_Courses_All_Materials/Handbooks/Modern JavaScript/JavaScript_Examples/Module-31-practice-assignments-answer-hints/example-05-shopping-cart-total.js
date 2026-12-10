/**
 * SKYNETIX SYSTEMS LLP — MODULE 31
 * Topic: Practice Assignments & Answer Hints
 * Example 5: Shopping cart total
 *
 * Concept: Thirty practice assignments covering fundamentals, functions, collections, DOM, forms, storage and fetch.
 * What to notice: Use reduce with an initial value of zero.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const cart = [{price: 100}, {price: 250}, {price: 50}];
console.log(cart.reduce((sum, item) => sum + item.price, 0));

// Student practice: change one value or add one extra test case.
