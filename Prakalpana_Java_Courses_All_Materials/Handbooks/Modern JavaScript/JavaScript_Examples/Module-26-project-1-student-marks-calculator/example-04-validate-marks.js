/**
 * SKYNETIX SYSTEMS LLP — MODULE 26
 * Topic: Project 1: Student Marks Calculator
 * Example 4: Validate marks
 *
 * Concept: Accept marks, validate values, calculate total and average, assign a grade and display the result.
 * What to notice: every checks all values.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const validMarks = [78, 85, 92];
const valid = validMarks.every(mark => mark >= 0 && mark <= 100);
console.log(valid);

// Student practice: change one value or add one extra test case.
