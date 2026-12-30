import React from "react";
import Navigation from "./components/Navigation";
import ShoeDetails from "./components/ShoeDetails";
const App = () => {
  return (
    <div className="p-10 xl:px-24">
      <Navigation />
      <ShoeDetails />
    </div>
  );
};

export default App;
