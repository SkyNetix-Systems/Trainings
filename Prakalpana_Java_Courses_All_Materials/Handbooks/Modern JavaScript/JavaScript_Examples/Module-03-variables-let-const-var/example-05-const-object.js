/**
 * SKYNETIX SYSTEMS LLP — MODULE 03
 * Topic: Variables: let, const & var
 * Example 5: const object
 *
 * Concept: Choose const by default, let for reassignment, and understand why var is avoided in modern code.
 * What to notice: const protects the binding, not nested object contents.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const student = { name: 'Asha' };
student.name = 'Ravi';
console.log(student.name);

// Student practice: change one value or add one extra test case.
