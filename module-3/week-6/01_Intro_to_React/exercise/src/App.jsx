import MoviesView from "./views/MoviesView/MoviesView";
import AppHeader from "./components/AppHeader";
export default function App() {
  return (
    <div id="movie-app">
      <AppHeader/>
      <main id="main-content">
        <MoviesView/>
      </main>
    </div>
  );
}



