import LoginPanel from './components/LoginPanel/LoginPanel';
import MainContent from './components/MainContent/MainContent';
import UserProvider from './context/UserProvider';

export default function App() {

  return (
    <div>
      <UserProvider>
        <header>
          <LoginPanel />
        </header>
        <main>
          <MainContent />
        </main>
      </UserProvider>
    </div>
  );
}
