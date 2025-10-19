import { NavLink } from 'react-router-dom';
import styles from './NavBar.module.css';
import { UserContext } from '../../context/UserContext';
import { useContext } from 'react';

export default function NavBar() {

  const {user} = useContext(UserContext);
  
  //<NavLink to={`/cart/${user.userId}`} className={styles.myCart}>MyCart</NavLink>
  //<NavLink to={`/cart/${user.userId}`} className={styles.myCart}>MyCart</NavLink>
  return (
    <nav className={styles.navBar}>
      <NavLink to="/" className={styles.home}>Home</NavLink>

      {/*When logged out what do they see*/}
      {!user && (
      <NavLink to="/login" className={styles.login}>Login</NavLink>
      )}

      {/*When logged in... */}
      {user && (
        <>
          {/*Logged in AND role is ADMIN*/}
          {user.role === "ROLE_ADMIN" && (
            <NavLink to="/add-product" className={styles.addNewProduct}>Add New Product</NavLink>
          )}
        <NavLink to="/logout" className={styles.logout}>Logout</NavLink>
        <NavLink to={`/cart/${user.userId}`} className={styles.myCart}>MyCart</NavLink>
      </> 
      )}
    </nav>
  );
}
