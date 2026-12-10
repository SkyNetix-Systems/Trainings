/**
 * SKYNETIX SYSTEMS LLP — MODULE 15
 * Topic: Errors & Debugging
 * Example 3: Throw an error
 *
 * Concept: SyntaxError, ReferenceError, TypeError, RangeError, console tools, try/catch, throw and debugger.
 * What to notice: throw signals that an operation cannot complete normally.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function withdraw(balance, amount) {
 if (amount > balance) throw new Error('Insufficient funds');
 return balance - amount;
}
console.log(withdraw(1000, 250));

// Student practice: change one value or add one extra test case.
