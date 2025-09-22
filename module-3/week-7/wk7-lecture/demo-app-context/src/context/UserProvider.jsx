import { useState } from 'react';
import { UserContext } from './UserContext';

// TODO: Understand every part of UserProvider
// - The children prop is a component that will have access to the UserContext

export default function UserProvider({ children }) {
  const [user, setUser] = useState(null);

  return (
    <UserContext.Provider value={{ user, setUser }}>
      {children}
    </UserContext.Provider>
  );
}
