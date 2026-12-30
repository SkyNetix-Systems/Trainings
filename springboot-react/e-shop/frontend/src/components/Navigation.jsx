import { useState } from "react";
import { Search, ShoppingCart, UserRound } from "lucide-react";

const Navigation = () => {
  const [search, setSearch] = useState("");

  const handleSearch = (e) => {
    e.preventDefault();

    if (search.trim()) {
      console.log("Searching for:", search);
    }
  };

  return (
    <nav className="flex items-center justify-between gap-6 bg-white px-8 py-4 shadow-md">
      {/* Logo */}
      <a href="/" className="shrink-0">
        <img
          src="/logo.png"
          alt="e-Shop Logo"
          className="h-16 w-auto object-contain"
        />
      </a>

      {/* Navigation Links */}
      <div className="flex shrink-0 items-center gap-6 font-medium text-gray-700">
        <a href="/men" className="hover:text-blue-600">
          Men
        </a>
        <a href="/women" className="hover:text-blue-600">
          Women
        </a>
        <a href="/kids" className="hover:text-blue-600">
          Kids
        </a>
        <a href="/contact" className="hover:text-blue-600">
          Contact
        </a>
      </div>

      {/* Search Bar */}
      <form
        onSubmit={handleSearch}
        className="flex min-w-40 max-w-md flex-1 items-center rounded-lg border border-gray-300 bg-gray-50 px-3 py-2 focus-within:border-blue-500 focus-within:ring-2 focus-within:ring-blue-100"
      >
        <input
          type="search"
          placeholder="Search products..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
          className="w-full bg-transparent text-sm text-gray-700 outline-none placeholder:text-gray-400"
        />

        <button
          type="submit"
          aria-label="Search products"
          className="ml-2 text-gray-500 hover:text-blue-600"
        >
          <Search size={20} />
        </button>
      </form>

      {/* Cart, Profile and Login */}
      <div className="flex shrink-0 items-center gap-5">
        {/* Cart */}
        <a
          href="/cart"
          className="flex items-center gap-2 font-medium text-gray-700 hover:text-blue-600"
        >
          <ShoppingCart size={22} />
          Cart
        </a>

        {/* Profile */}
        <a
          href="/profile"
          aria-label="My Profile"
          title="My Profile"
          className="flex items-center justify-center rounded-full border border-gray-300 p-2 text-gray-700 hover:border-blue-600 hover:bg-blue-50 hover:text-blue-600"
        >
          <UserRound size={22} />
        </a>

        {/* Login */}
        <a
          href="/login"
          className="rounded-lg bg-blue-600 px-5 py-2 font-semibold text-white hover:bg-blue-700"
        >
          Login
        </a>
      </div>
    </nav>
  );
};

export default Navigation;
