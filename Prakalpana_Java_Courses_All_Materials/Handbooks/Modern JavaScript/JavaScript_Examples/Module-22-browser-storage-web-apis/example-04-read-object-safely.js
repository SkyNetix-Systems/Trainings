/**
 * SKYNETIX SYSTEMS LLP — MODULE 22
 * Topic: Browser Storage & Web APIs
 * Example 4: Read object safely
 *
 * Concept: localStorage, sessionStorage concepts, JSON storage, dialogs and safe handling of stored values.
 * What to notice: Production code should also handle invalid stored JSON.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const rawSettings = localStorage.getItem('settings');
const savedSettings = rawSettings ? JSON.parse(rawSettings) : { fontSize: 14 };
console.log(savedSettings);

// Student practice: change one value or add one extra test case.
