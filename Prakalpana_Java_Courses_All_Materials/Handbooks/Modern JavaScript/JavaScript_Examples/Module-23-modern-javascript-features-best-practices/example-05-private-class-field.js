/**
 * SKYNETIX SYSTEMS LLP — MODULE 23
 * Topic: Modern JavaScript Features & Best Practices
 * Example 5: Private class field
 *
 * Concept: Optional chaining, nullish coalescing, logical assignment, numeric separators, private fields and clean coding habits.
 * What to notice: A # private field is accessible only inside its class.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

class Account {
 #balance = 0;
 deposit(amount) { this.#balance += amount; }
 getBalance() { return this.#balance; }
}
const account = new Account();
account.deposit(500);
console.log(account.getBalance());

// Student practice: change one value or add one extra test case.
