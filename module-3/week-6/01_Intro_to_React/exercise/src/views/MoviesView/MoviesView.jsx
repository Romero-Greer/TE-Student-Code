import MovieService from "../../services/MovieService";
import styles from "./MoviesView.module.css";
export default function MoviesView() {

  function handleClick(movieId) {
    const movieUpdate = movies.map ((movie) =>
    movie.id === movieId ? 
      {...movie, userLiked: !movie.userLiked} : movie
    );
  }

  let movieInfo = MovieService.getMovies();


  return (
    <>
      <header id="movie-list-header">
        <h2>Movies List</h2>
      </header>
      <div>
        <table className={styles.tableFull}>
          <thead>
            <th className={styles.movieTitle}>Title</th>
            <th>Release Date</th>
            <th>Rating</th>
            <th>Director</th>
            <th>Like Status</th>
          </thead>
          <tbody>
            {movieInfo.map((movie) =>
            <tr key={movie.id}>
              <td className={styles.movieTitle}>{movie.title}</td>
              <td>{movie.releaseDate}</td>
              <td>{movie.rating}</td>
              <td>{movie.director}</td>
              <td>
                <button className={styles.likeButton} onClick={handleClick}>{movie.userLiked ? "Unlike" : "Like"}</button>
              </td>
            </tr>
            )}
          </tbody>
        </table>
      </div>
    </>
  );
}