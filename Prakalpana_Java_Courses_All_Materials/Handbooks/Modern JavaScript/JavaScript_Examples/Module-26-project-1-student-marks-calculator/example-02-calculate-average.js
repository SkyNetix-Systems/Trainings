/**
 * SKYNETIX SYSTEMS LLP — MODULE 26
 * Topic: Project 1: Student Marks Calculator
 * Example 2: Calculate average
 *
 * Concept: Accept marks, validate values, calculate total and average, assign a grade and display the result.
 * What to notice: toFixed formats a number as a string.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const marks2 = [78, 85, 92];
const average = marks2.reduce((sum, mark) => sum + mark, 0) / marks2.length;
console.log(average.toFixed(2));

// Student practice: change one value or add one extra test case.
