import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import ViewProvider from './context/ViewProvider.jsx';
import axios from 'axios';
import UserProvider from './context/UserProvider.jsx';

import App from './App.jsx'

/* import fontawesome core */
import { library } from '@fortawesome/fontawesome-svg-core'
import { faXmark } from '@fortawesome/free-solid-svg-icons'

/* add icons to the library */
library.add(faXmark);

/* sets the base url for server API communication with axios */
axios.defaults.baseURL = import.meta.env.VITE_REMOTE_API;

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <ViewProvider>
      <UserProvider>
        <App />
      </UserProvider>
    </ViewProvider>
  </StrictMode>,
)
