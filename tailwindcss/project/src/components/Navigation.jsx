import { TbShoppingBag } from "react-icons/tb";
import { useState } from "react";
import NikeLogo from "../assets/nike-logo.svg?react";
import { RxHamburgerMenu } from "react-icons/rx";

const ROUTES = [
  { name: "Home", href: "#" },
  { name: "Services", href: "#" },
  { name: "Pricing", href: "#" },
  { name: "Contact", href: "#" },
  { name: "About", href: "#" },
];

const Navigation = () => {
  const [isOpen, setIsOpen] = useState(false);

  return (
    <nav className="flex flex-wrap items-center justify-between px-6 py-4 lg:px-16">
      {/* Logo */}
      <a href="#" aria-label="Nike Home">
        <NikeLogo className="h-12 w-20" />
      </a>

      {/* Hamburger - Mobile only */}
      <button
        type="button"
        aria-label="Toggle navigation"
        aria-expanded={isOpen}
        onClick={() => setIsOpen(!isOpen)}
        className="rounded-full p-3 hover:bg-gray-100 active:bg-gray-200 lg:hidden"
      >
        <RxHamburgerMenu size={28} />
      </button>

      {/* Navigation Links */}
      <ul
        className={`
          ${isOpen ? "flex" : "hidden"}
          order-3 w-full flex-col text-lg
          lg:flex lg:w-auto lg:flex-row lg:items-center lg:gap-2
        `}
      >
        {ROUTES.map((route) => (
          <li
            key={route.name}
            className="lg:space-x-8 rounded-lg lg:border-none px-3 py-3 text-gray-700 hover:bg-blue-500 hover:text-white"
          >
            <a href={route.href} onClick={() => setIsOpen(false)}>
              {route.name}
            </a>
          </li>
        ))}
      </ul>

      {/* Shopping Bag */}
      {(!isOpen || window.innerWidth >= 1024) && (
        <div className="order-4 flex w-full justify-start py-3 lg:order-none lg:w-auto lg:py-0">
          <button
            type="button"
            aria-label="Shopping bag"
            className="flex h-12 w-12 items-center justify-center rounded-full bg-white shadow-md hover:bg-gray-100"
          >
            <TbShoppingBag size={28} />
          </button>
        </div>
      )}
    </nav>
  );
};

export default Navigation;
