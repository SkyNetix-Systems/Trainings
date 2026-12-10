/**
 * SKYNETIX SYSTEMS LLP — MODULE 31
 * Topic: Practice Assignments & Answer Hints
 * Example 3: Palindrome
 *
 * Concept: Thirty practice assignments covering fundamentals, functions, collections, DOM, forms, storage and fetch.
 * What to notice: This simple version ignores spaces and punctuation only if you extend it.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function isPalindrome(word) {
 const clean = word.toLowerCase();
 return clean === clean.split('').reverse().join('');
}
console.log(isPalindrome('level'));

// Student practice: change one value or add one extra test case.
