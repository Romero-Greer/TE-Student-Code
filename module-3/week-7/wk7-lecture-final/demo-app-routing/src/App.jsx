import { BrowserRouter, Routes, Route } from 'react-router-dom';
import AppHeader from './components/AppHeader/AppHeader';
import NavBar from './components/NavBar/NavBar';
import HomeView from './views/HomeView';
import LoginView from './views/LoginView';
import LogoutView from './views/LogoutView';
import AboutUsView from './views/AboutUsView';
import ProductListView from './views/ProductListView/ProductListView';
import ProductDetailView from './views/ProductDetailView/ProductDetailView';
import AdminView from './views/AdminView';
import PageNotFoundView from './views/PageNotFoundView';
import ProtectedRoute from './components/ProtectedRoute';
import UserProvider from './context/UserProvider';

export default function App() {


  //TODO: Understand the existing routes
  //TODO: Implement a route that accepts a product id.
  

  return (
    <div id="store-app">
      <BrowserRouter>
        <AppHeader />
        <UserProvider>
          <main>
              <NavBar />
              <Routes>
                <Route path="/" element={<HomeView />} />
                <Route path="/about" element={<AboutUsView />} />
                <Route path="/products" element={<ProductListView />} />
                <Route path="/products/:id" element={<ProductDetailView />} />
                <Route path="/login" element={<LoginView />} />
                <Route path="/logout" element={<LogoutView />} />
                <Route
                  path="/admin"
                  element={
                    <ProtectedRoute>
                      <AdminView />
                    </ProtectedRoute>
                  }
                />
                <Route path="*" element={<PageNotFoundView />} />
              </Routes>
          </main>
        </UserProvider>
      </BrowserRouter>
    </div>
  );
}
