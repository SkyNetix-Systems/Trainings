// Import StrictMode from React.
// StrictMode helps identify potential problems in your application during development.
import { StrictMode } from "react";

// Import createRoot to create the React root.
// This is the starting point where React connects to the HTML page.
import { createRoot } from "react-dom/client";

// Import the global CSS file for styling the application.
import "./index.css";

// Import the main App component.
// App contains the main UI of our React application.
import App from "./App.jsx";

// Find the HTML element with id="root".
// Create a React root inside that element and render our application.
createRoot(document.getElementById("root")).render(
  // Wrap the application inside StrictMode.
  // This enables additional development-time checks.
  <StrictMode>
    <App />
  </StrictMode>,
);
