import "./Hero.css";
import Carousel from "react-bootstrap/Carousel";
import { Paper } from "@mui/material";
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faCirclePlay } from "@fortawesome/free-solid-svg-icons";
import { Link, useNavigate } from "react-router-dom";
import Button from "react-bootstrap/Button";

const Hero = ({ movies }) => {
  const navigate = useNavigate();

  const reviews = (movieId) => {
    navigate(`/Reviews/${movieId}`);
  };

  return (
    <div className="movie-carousel-container">
      <Carousel>
        {movies?.map((movie, index) => {
          const rawId = movie.imdbId ?? movie.id ?? movie._id;
          const id =
            typeof rawId === "object" && rawId !== null
              ? (rawId.$oid ?? rawId.id ?? "")
              : (rawId ?? "");
          const slideKey = id ? `${id}-${index}` : `movie-${index}`;
          const trailerId = movie.trailerLink?.slice(-11);

          return (
            <Carousel.Item key={slideKey}>
              <Paper>
                <div className="movie-card-container">
                  <div
                    className="movie-card"
                    style={{ "--img": `url(${movie.backdrops?.[0] ?? ""})` }}
                  >
                    <div className="movie-detail">
                      <div className="movie-poster">
                        <img
                          src={movie.poster || movie.backdrops?.[0]}
                          alt={movie.title}
                        />
                      </div>
                      <div className="movie-title">
                        <h4>{movie.title}</h4>
                      </div>
                      <div className="movie-buttons-container">
                        {trailerId && (
                          <Link to={`/Trailer/${trailerId}`}>
                            <div className="play-button-icon-container">
                              <FontAwesomeIcon
                                className="play-button-icon"
                                icon={faCirclePlay}
                              />
                            </div>
                          </Link>
                        )}

                        <div className="movie-review-button-container">
                          <Button
                            variant="info"
                            onClick={() => reviews(id || index)}
                          >
                            Reviews
                          </Button>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </Paper>
            </Carousel.Item>
          );
        })}
      </Carousel>
    </div>
  );
};

export default Hero;
