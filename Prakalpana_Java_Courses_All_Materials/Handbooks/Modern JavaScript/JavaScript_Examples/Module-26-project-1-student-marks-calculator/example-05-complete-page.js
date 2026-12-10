/**
 * SKYNETIX SYSTEMS LLP — MODULE 26
 * Topic: Project 1: Student Marks Calculator
 * Example 5: Complete page
 *
 * Concept: Accept marks, validate values, calculate total and average, assign a grade and display the result.
 * What to notice: Use the interactive form in this project page.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const form = document.querySelector('#marksForm');
form.addEventListener('submit', event => {
 event.preventDefault();
 const marks = ['mark1','mark2','mark3'].map(id => Number(document.getElementById(id).value));
 const result = document.querySelector('#projectResult');
 if (!marks.every(m => Number.isFinite(m) && m >= 0 && m <= 100)) { result.textContent = 'Enter marks from 0 to 100.'; return; }
 const total = marks.reduce((sum, m) => sum + m, 0);
 const average = total / marks.length;
 const grade = average >= 90 ? 'A' : average >= 75 ? 'B' : average >= 50 ? 'C' : 'Needs practice';
 result.textContent = `Total: ${total} | Average: ${average.toFixed(2)} | Grade: ${grade}`;
});

// Student practice: change one value or add one extra test case.
