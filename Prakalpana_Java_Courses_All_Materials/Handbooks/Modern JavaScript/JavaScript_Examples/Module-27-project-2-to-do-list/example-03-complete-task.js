/**
 * SKYNETIX SYSTEMS LLP — MODULE 27
 * Topic: Project 2: To-do List
 * Example 3: Complete task
 *
 * Concept: Add tasks, mark complete, delete tasks, count remaining tasks and persist tasks with localStorage.
 * What to notice: map creates an updated array.
 *
 * Run environment: Browser DevTools Console or Node.js (unless browser APIs are added).
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function toggleTask(id) {
 tasks = tasks.map(task => task.id === id ? { ...task, completed: !task.completed } : task);
}
console.log('Use the page controls to toggle tasks.');

// Student practice: change one value or add one extra test case.
