import { BrowserRouter, Routes, Route } from 'react-router-dom';
import NavBar from './components/NavBar/NavBar';
import LoginView from './views/LoginView/LoginView';
import LogoutView from './views/LogoutView';
import RegisterView from './views/RegisterView/RegisterView';
import Home from './views/Home';
import ProductDetails from './views/ProductDetail';
import AddProducts from './views/AddProduct';
import CartDetails from './views/CartDetails';
import ProtectedRoute from './components/ProtectedRoute';
import AddProduct from './views/AddProduct';
import AllCarts from './views/AllCarts';

export default function App() {

  return (
    <div id="cart-app">
      <BrowserRouter>
        <NavBar />
        <main>
          <Routes>
            <Route path="/login" element={<LoginView />} />
            <Route path="/logout" element={<LogoutView />} />
            <Route path="/register" element={<RegisterView />} />
            <Route path='/' element={<Home />} />
            <Route path='/product/:id' element={<ProtectedRoute><ProductDetails/></ProtectedRoute>} />
            <Route path='/add' element={<ProtectedRoute><AddProducts /></ProtectedRoute>} />
            <Route path='/cart/:id' element={<ProtectedRoute><CartDetails/></ProtectedRoute>} />
            <Route path='/add-product' element={<ProtectedRoute><AddProduct/></ProtectedRoute>} />
            <Route path='/get-carts' element={<ProtectedRoute><AllCarts/></ProtectedRoute>} />
          </Routes>
        </main>
      </BrowserRouter>
    </div>
  );
}
