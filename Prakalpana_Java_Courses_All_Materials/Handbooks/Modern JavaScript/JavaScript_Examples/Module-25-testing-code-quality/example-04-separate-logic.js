/**
 * SKYNETIX SYSTEMS LLP — MODULE 25
 * Topic: Testing & Code Quality
 * Example 4: Separate logic
 *
 * Concept: console.assert, normal and boundary tests, invalid input, pure functions and readable naming.
 * What to notice: Pure calculation functions are easier to test.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function calculateTotal(items) {
 return items.reduce((sum, item) => sum + item.price, 0);
}
console.log(calculateTotal([{price: 10}, {price: 20}]));

// Student practice: change one value or add one extra test case.
