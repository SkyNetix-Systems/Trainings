/**
 * SKYNETIX SYSTEMS LLP — MODULE 29
 * Topic: Project 4: Weather Dashboard (API Practice)
 * Example 4: Error state
 *
 * Concept: Request weather data from a documented API, show loading and errors, and keep private API keys out of frontend code.
 * What to notice: Network and HTTP errors should be handled.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

try { await loadWeather('/api/weather'); }
catch (error) { document.querySelector('#weatherStatus').textContent = `Unable to load: ${error.message}`; }

// Student practice: change one value or add one extra test case.
