/**
 * SKYNETIX SYSTEMS LLP — MODULE 27
 * Topic: Project 2: To-do List
 * Example 2: Add task
 *
 * Concept: Add tasks, mark complete, delete tasks, count remaining tasks and persist tasks with localStorage.
 * What to notice: Keep data separate from rendering.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

let tasks = [];
function addTask(title) {
 tasks.push({ id: Date.now(), title, completed: false });
}
addTask('Read arrays');
console.log(tasks);

// Student practice: change one value or add one extra test case.
