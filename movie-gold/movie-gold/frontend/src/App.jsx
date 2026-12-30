import { useEffect, useState } from "react";
import { Routes, Route } from "react-router-dom";
import "./App.css";
import apiClient from "./api/axiosConfig";
import Layout from "./components/Layout";
import Home from "./components/home/Home";

const App = () => {
  const [movies, setMovies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const getMovies = async () => {
      try {
        const response = await apiClient.get("/v1/movies");
        setMovies(response.data);
      } catch (err) {
        console.error("Failed to fetch movies:", err);
        setError("Failed to load movies.");
      } finally {
        setLoading(false);
      }
    };

    getMovies();
  }, []);

  if (loading) return <div className="App">Loading...</div>;
  if (error) return <div className="App">{error}</div>;
  if (movies.length === 0) return <div className="App">No movies found.</div>;

  return (
    <div className="App">
      <Routes>
        <Route path="/" element={<Layout />}>
          <Route index element={<Home movies={movies} />} />
          <Route path="/Trailer/:ytTrailerId" element={<Trailer />} />
          <Route path="/Reviews/:movieId" element={<Reviews />} />
        </Route>
      </Routes>
    </div>
  );
};

export default App;
