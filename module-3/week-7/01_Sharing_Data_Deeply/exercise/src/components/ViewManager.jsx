import { useContext } from 'react';
import LoginView from '../views/LoginView/LoginView';
import MoviesView from '../views/MoviesView';
import MyLikesView from '../views/MyLikesView';
import { ViewContext } from '../context/ViewContext';

export default function ViewManager() {
  const { view } = useContext(ViewContext);

  return (
    <main id="main-content">
      {view === 'LOGIN' &&
        <LoginView />
      }
      {view === 'MOVIES' &&
        <MoviesView />
      }
      {view === 'LIKES' &&
        <MyLikesView />
      }
    </main>
  );
}
