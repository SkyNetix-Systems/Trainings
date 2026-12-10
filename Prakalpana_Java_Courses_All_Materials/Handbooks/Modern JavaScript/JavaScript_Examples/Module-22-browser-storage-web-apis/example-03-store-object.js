/**
 * SKYNETIX SYSTEMS LLP — MODULE 22
 * Topic: Browser Storage & Web APIs
 * Example 3: Store object
 *
 * Concept: localStorage, sessionStorage concepts, JSON storage, dialogs and safe handling of stored values.
 * What to notice: Convert objects to JSON before storing.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

const settings = { fontSize: 16 };
localStorage.setItem('settings', JSON.stringify(settings));

// Student practice: change one value or add one extra test case.
