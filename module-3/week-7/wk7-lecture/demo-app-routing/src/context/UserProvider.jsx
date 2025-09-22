import { useState } from 'react';
import { UserContext } from './UserContext';

export default function UserProvider({ children }) {
  const [user, setUser] = useState(() => getUserFromStorage());

  // When a user comes back to the app or refreshes the page, check for user in local storage
  function getUserFromStorage() {
    const user = JSON.parse(localStorage.getItem('user'));

    // If user exists in local storage, return the user object
    if (user) {
      return user;
    }

    // If no user in local storage, return null
    return null;
  }

  return (
    <UserContext.Provider value={{ user, setUser }}>
      {children}
    </UserContext.Provider>
  );
}
