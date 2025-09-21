import { useEffect } from 'react';
import AppHeader from './components/AppHeader';
import Nav from './components/Nav/Nav';
import ViewManager from './components/ViewManager';
import axios from 'axios';

export default function App() {

  // When a user comes back to the app or refreshes the page, check for user/token in local storage and validate it
  useEffect(() => {
    const user = JSON.parse(localStorage.getItem('user'));
    const token = localStorage.getItem('token');

    if (user && token) {
      // Set the token in the axios default headers
      axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
      // TODO: Assign user to context
    }
  }, []);

  return (
    <div id="movie-app">
      <AppHeader />
      <Nav />
      <ViewManager />
    </div>
  );
}
