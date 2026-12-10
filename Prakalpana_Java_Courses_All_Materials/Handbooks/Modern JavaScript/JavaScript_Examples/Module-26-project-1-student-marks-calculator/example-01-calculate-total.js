/**
 * SKYNETIX SYSTEMS LLP — MODULE 26
 * Topic: Project 1: Student Marks Calculator
 * Example 1: Calculate total
 *
 * Concept: Accept marks, validate values, calculate total and average, assign a grade and display the result.
 * What to notice: Change the marks and check the total.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const marks = [78, 85, 92];
const total = marks.reduce((sum, mark) => sum + mark, 0);
console.log(total);

// Student practice: change one value or add one extra test case.
