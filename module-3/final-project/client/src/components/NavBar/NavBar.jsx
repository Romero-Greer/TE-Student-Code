import { NavLink } from 'react-router-dom';
import styles from './NavBar.module.css';
import { UserContext } from '../../context/UserContext';
import { useContext } from 'react';

export default function NavBar() {

  const {user} = useContext(UserContext);
  //<NavLink to={`/cart/${user.userId}`} className={styles.myCart}>MyCart</NavLink>
  return (
    <nav className={styles.navBar}>
      <NavLink to="/" className={styles.home}>Home</NavLink>
      <NavLink to="/login" className={styles.login}>Login</NavLink>
      <NavLink to="/logout" className={styles.logout}>Logout</NavLink>
      <NavLink to={`/cart/${user.userId}`} className={styles.myCart}>MyCart</NavLink>
    </nav>
  );
}
