import React from "react";
import nike1 from "../assets/n1-min.png";
const ShoeDetails = () => {
  return (
    <div className="flex flex-col lg:flex-row-reverse">
      {/* Shoe Image */}
      <div className="flex-1">
        <img src={nike1} />
      </div>

      {/* Shoe Details */}
      <div className="flex-1 space-y-6">
        <div className="text-5xl font-black md:text-9xl">Nike Air max 270</div>

        <div className="font-medium md:text-xl">
          {
            "The Nike Air Max 270 is a lifestyle shoe that's sure to turn heads with its vibrant color gradient."
          }
        </div>

        <div className="text-3xl font-extrabold md:text-6xl">$100</div>
        <div className="flex flex-col">
          <button className="h-14 w-44 rounded bg-black font-bold text-white hover:bg-gray-900 active:bg-gray-700">
            Add to Bag
          </button>

          <a href="#" className="text-lg font-bold hover:underline">
            View Details
          </a>
        </div>
      </div>
    </div>
  );
};

export default ShoeDetails;
