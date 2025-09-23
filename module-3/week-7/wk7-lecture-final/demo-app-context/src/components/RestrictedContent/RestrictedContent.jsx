import HotelList from '../HotelList/HotelList';
import styles from './RestrictedContent.module.css';
import { useContext } from 'react';
import { UserContext } from '../../context/UserContext';

export default function RestrictedContent() {

  //TODO: Extract the UserContext
  //Note that we can do this even though we are several levels down from App.jsx!

  const { user } = useContext(UserContext);

  return (
    <div className={styles.restrictedContent}>
      {/* Display the user data */}
      {/* Display, using truthy/falsy, the Hotel List component or tell the user to login first. */}
      {user ? (
        <>
          <p>Welcome back <strong>{user.username}</strong>!</p>
          <HotelList />
        </>
      ) : (
        <p>Please log in to see Hotel List.</p>
      )}
    </div>
  );
}
