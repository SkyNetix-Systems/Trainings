/**
 * SKYNETIX SYSTEMS LLP — MODULE 16
 * Topic: DOM: Selecting & Changing Page Elements
 * Example 5: Create element
 *
 * Concept: DOM selection, textContent, style, classList, createElement and safe page updates.
 * What to notice: Create an element, set its text, then append it.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const item = document.createElement('li');
item.textContent = 'Practise arrays';
document.querySelector('#taskList').append(item);

// Student practice: change one value or add one extra test case.
