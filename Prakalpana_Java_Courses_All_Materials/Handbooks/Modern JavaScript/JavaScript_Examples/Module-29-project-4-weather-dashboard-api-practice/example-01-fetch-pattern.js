/**
 * SKYNETIX SYSTEMS LLP — MODULE 29
 * Topic: Project 4: Weather Dashboard (API Practice)
 * Example 1: Fetch pattern
 *
 * Concept: Request weather data from a documented API, show loading and errors, and keep private API keys out of frontend code.
 * What to notice: Always check response.ok.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

async function loadWeather(url) {
 const response = await fetch(url);
 if (!response.ok) throw new Error(`HTTP ${response.status}`);
 return response.json();
}
console.log('Use a documented weather API URL here.');

// Student practice: change one value or add one extra test case.
