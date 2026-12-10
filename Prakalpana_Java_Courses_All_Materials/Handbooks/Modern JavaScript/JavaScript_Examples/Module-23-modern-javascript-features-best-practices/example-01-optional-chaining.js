/**
 * SKYNETIX SYSTEMS LLP — MODULE 23
 * Topic: Modern JavaScript Features & Best Practices
 * Example 1: Optional chaining
 *
 * Concept: Optional chaining, nullish coalescing, logical assignment, numeric separators, private fields and clean coding habits.
 * What to notice: Avoids errors when a property is missing.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const order = { customer: { name: 'Asha' } };
console.log(order.customer?.name);
console.log(order.delivery?.address);

// Student practice: change one value or add one extra test case.
