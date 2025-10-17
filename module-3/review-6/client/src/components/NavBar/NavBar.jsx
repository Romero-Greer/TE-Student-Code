import { NavLink } from 'react-router-dom';
import styles from './NavBar.module.css';

export default function NavBar() {
  return (
    <nav className={styles.navBar}>
      <NavLink to="/">Home</NavLink>
      <NavLink to="/login">Login</NavLink>
      <NavLink to="/logout">Logout</NavLink>
      <NavLink to="/add">Add Pet</NavLink>
      <NavLink to="/add-parent">Add Parent</NavLink>
      <NavLink to="/adopt">Adopt</NavLink>
    </nav>
  );
}
