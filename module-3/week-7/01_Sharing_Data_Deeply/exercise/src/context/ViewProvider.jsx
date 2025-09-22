import { useState } from 'react';
import { ViewContext } from './ViewContext';

export default function ViewProvider({ children }) {
  const [view, setView] = useState('MOVIES');

  return (
    <ViewContext.Provider value={{ view, setView }}>
      {children}
    </ViewContext.Provider>
  );
}
