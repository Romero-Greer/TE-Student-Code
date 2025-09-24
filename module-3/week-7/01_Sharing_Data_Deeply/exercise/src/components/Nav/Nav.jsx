import { useContext } from 'react';
import { ViewContext } from '../../context/ViewContext';
import axios from 'axios';
import { UserContext } from '../../context/UserContext';

import styles from './Nav.module.css';

export default function Nav() {
  const { setView } = useContext(ViewContext);
  const { user } = useContext(UserContext);
  const isLoggedIn = (user !== null) ? true : false;
  
  const { setUser } = useContext(UserContext);

  function handleLogout() {
    // Remove auth data from local storage
    localStorage.removeItem('user');
    localStorage.removeItem('token');

    // Clear auth token from axios
    delete axios.defaults.headers.common['Authorization'];

    // TODO: Set the user to null and set the view to 'MOVIES'
    setUser(null);
    setView('MOVIES');
  }

  return (
    <nav className={styles.nav}>
      <a onClick={() => setView('MOVIES')}>Movies</a>

      { isLoggedIn ? (
        <>
          <a onClick={() => setView('LIKES')}>My Likes</a>
          <a onClick={handleLogout}>Logout</a>
        </>
      ) : (
        <a onClick={() => setView('LOGIN')}>Login</a>
      )}
    </nav>
  );
}