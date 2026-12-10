/**
 * SKYNETIX SYSTEMS LLP — MODULE 25
 * Topic: Testing & Code Quality
 * Example 5: Readable names
 *
 * Concept: console.assert, normal and boundary tests, invalid input, pure functions and readable naming.
 * What to notice: Names should communicate the meaning of data.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const invoices = [{ paid: true }, { paid: false }, { paid: false }];
const unpaidInvoices = invoices.filter(invoice => !invoice.paid);
console.log(unpaidInvoices.length);

// Student practice: change one value or add one extra test case.
