/**
 * SKYNETIX SYSTEMS LLP — MODULE 27
 * Topic: Project 2: To-do List
 * Example 4: Delete task
 *
 * Concept: Add tasks, mark complete, delete tasks, count remaining tasks and persist tasks with localStorage.
 * What to notice: filter removes a selected item.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function deleteTask(id) { tasks = tasks.filter(task => task.id !== id); }
console.log('filter keeps tasks that do not match the deleted id');

// Student practice: change one value or add one extra test case.
