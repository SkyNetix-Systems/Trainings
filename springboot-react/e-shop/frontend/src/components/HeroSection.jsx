import React from "react";
import HeroImage from "../assets/img/hero-img.png";

const HeroSection = () => {
  return (
    <section
      className="
        relative
        flex
        h-screen
        w-full
        items-center
        bg-cover
        bg-center
        bg-no-repeat
      "
      style={{
        backgroundImage: `url(${HeroImage})`,
      }}
    >
      {/* Dark overlay */}
      <div className="absolute inset-0 bg-black/20"></div>

      {/* Heading positioned on the LEFT */}
      <div className="relative z-10 ml-10 lg:ml-16">
        {/* Small category heading */}
        <h2 className="text-xl font-medium text-white lg:text-2xl">
          T-Shirts/Tops
        </h2>

        {/* Large promotional heading */}
        <p className="mt-4 text-4xl font-bold text-white md:text-5xl lg:text-6xl">
          Summer Value Pack
        </p>

        {/* Promotional description */}
        <p className="mt-4 text-lg font-medium text-white md:text-xl lg:text-2xl">
          Cool / Colorful / Comfy
        </p>

        {/* Shop Now button */}
        <button
          className="
            mt-6
            rounded
            bg-black
            px-6
            py-3
            font-semibold
            text-white
            transition
            hover:bg-gray-200
            hover:text-black
          "
        >
          Shop Now
        </button>
      </div>
    </section>
  );
};

export default HeroSection;
