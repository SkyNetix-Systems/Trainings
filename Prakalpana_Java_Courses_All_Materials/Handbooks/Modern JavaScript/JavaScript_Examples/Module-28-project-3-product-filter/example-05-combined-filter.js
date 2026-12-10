/**
 * SKYNETIX SYSTEMS LLP — MODULE 28
 * Topic: Project 3: Product Filter
 * Example 5: Combined filter
 *
 * Concept: Filter products by category and maximum price, sort results and show an empty state.
 * What to notice: Show a friendly empty-state message.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const result = products.filter(p => p.category === 'Stationery' && p.price <= 100).sort((a,b) => a.price-b.price);
console.log(result.length ? result : 'No products match');

// Student practice: change one value or add one extra test case.
