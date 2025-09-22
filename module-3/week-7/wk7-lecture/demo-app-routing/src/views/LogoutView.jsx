import { useEffect, useContext } from 'react';
import { Navigate } from 'react-router-dom';
import { UserContext } from '../context/UserContext';

export default function LogoutView() {
  const { setUser } = useContext(UserContext);

  useEffect(() => {
    // Clear user data from context and local storage
    setUser(null);
    localStorage.removeItem('user');
    // it's valid to leave the dependency array empty here because we only want to run this effect once when the component mounts
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return <Navigate to="/" />;
}
