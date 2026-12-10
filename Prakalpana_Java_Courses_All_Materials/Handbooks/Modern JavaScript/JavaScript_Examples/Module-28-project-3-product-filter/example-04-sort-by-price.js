/**
 * SKYNETIX SYSTEMS LLP — MODULE 28
 * Topic: Project 3: Product Filter
 * Example 4: Sort by price
 *
 * Concept: Filter products by category and maximum price, sort results and show an empty state.
 * What to notice: Copy before sorting to preserve the original.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

console.log([...products].sort((a, b) => a.price - b.price));

// Student practice: change one value or add one extra test case.
