/**
 * SKYNETIX SYSTEMS LLP — MODULE 27
 * Topic: Project 2: To-do List
 * Example 5: Render and save
 *
 * Concept: Add tasks, mark complete, delete tasks, count remaining tasks and persist tasks with localStorage.
 * What to notice: The interactive page includes complete add/toggle/delete/save logic.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function saveTasks() { localStorage.setItem('skynetix-tasks', JSON.stringify(tasks)); }
function loadTasks() { try { tasks = JSON.parse(localStorage.getItem('skynetix-tasks')) || []; } catch { tasks = []; } }
loadTasks(); console.log(tasks);

// Student practice: change one value or add one extra test case.
