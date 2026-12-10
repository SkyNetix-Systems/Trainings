/**
 * SKYNETIX SYSTEMS LLP — MODULE 26
 * Topic: Project 1: Student Marks Calculator
 * Example 3: Grade function
 *
 * Concept: Accept marks, validate values, calculate total and average, assign a grade and display the result.
 * What to notice: Return as soon as a condition matches.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function getGrade(avg) {
 if (avg >= 90) return 'A';
 if (avg >= 75) return 'B';
 if (avg >= 50) return 'C';
 return 'Needs practice';
}
console.log(getGrade(85));

// Student practice: change one value or add one extra test case.
