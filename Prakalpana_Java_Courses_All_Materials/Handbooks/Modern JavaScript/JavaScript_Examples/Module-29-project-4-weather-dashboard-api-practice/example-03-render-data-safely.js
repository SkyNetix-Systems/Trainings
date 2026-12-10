/**
 * SKYNETIX SYSTEMS LLP — MODULE 29
 * Topic: Project 4: Weather Dashboard (API Practice)
 * Example 3: Render data safely
 *
 * Concept: Request weather data from a documented API, show loading and errors, and keep private API keys out of frontend code.
 * What to notice: Use textContent for plain data output.
 *
 * Run environment: Browser DevTools Console or a browser page.
 * Tip: Read the comments, predict the result, run the code, then change a value.
 */

function showWeather(data) {
 document.querySelector('#weatherResult').textContent = JSON.stringify(data, null, 2);
}

// Student practice: change one value or add one extra test case.
