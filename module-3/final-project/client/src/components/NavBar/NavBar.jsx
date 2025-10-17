import { NavLink } from 'react-router-dom';
import styles from './NavBar.module.css';

export default function NavBar() {
  return (
    <nav className={styles.navBar}>
      <NavLink to="/" className={styles.home}>Home</NavLink>
      <NavLink to="/login" className={styles.login}>Login</NavLink>
      <NavLink to="/logout" className={styles.logout}>Logout</NavLink>
      <NavLink to="/cart/:id" className={styles.myCart}>MyCart</NavLink>
    </nav>
  );
}
