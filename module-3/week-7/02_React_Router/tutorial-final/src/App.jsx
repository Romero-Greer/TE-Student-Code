import { BrowserRouter } from 'react-router-dom';
import AppHeader from './components/AppHeader/AppHeader';
import AppNav from './components/AppNav/AppNav';
import MainContent from './components/MainContent';

export default function App() {

  return (
    <div id="quote-app">
      <BrowserRouter>
        <AppHeader />
        <AppNav />
        <MainContent />
      </BrowserRouter>
    </div>
  );
}
