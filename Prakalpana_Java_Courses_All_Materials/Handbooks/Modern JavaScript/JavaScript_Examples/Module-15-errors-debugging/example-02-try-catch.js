/**
 * SKYNETIX SYSTEMS LLP — MODULE 15
 * Topic: Errors & Debugging
 * Example 2: try / catch
 *
 * Concept: SyntaxError, ReferenceError, TypeError, RangeError, console tools, try/catch, throw and debugger.
 * What to notice: Catch exceptions and show a useful message.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

try { JSON.parse('{bad json}'); }
catch (error) { console.error('Could not read JSON:', error.message); }

// Student practice: change one value or add one extra test case.
