import './App.css';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import NavBar from './Components/CommonComponents/NavBar';
import Home from './Components/pages/Home';
import MainLayout from './Components/Layout/MainLayout';
import Products from './Components/pages/Products';
import Cart from './Components/pages/Cart';
import DomainProoduct from './Components/pages/DomainProoduct';
import ProductLayout from './Components/Layout/ProductLayout';
import SingleProduct from './Components/pages/SingleProduct';
import { AuthProvider } from './Context/AuthContext';
import AuthPage from './AuthComponent/AuthPage';
import Profile from './AuthComponent/Profile';
function App() {
  return (
    <>
      <AuthProvider>
        <BrowserRouter>

          <Routes>
            <Route element={<MainLayout />} >
              <Route path='/' element={<Home />} />

              <Route path='/contact' element={<Cart />} />
              <Route path='/auth' element={<AuthPage />} />
              <Route path='/profile' element={<Profile/>}/>
              <Route path='/products' element={<ProductLayout />} >
                <Route index element={<Products />} />
                <Route path=':product' element={<DomainProoduct />} />
                <Route path=':product/:id' element={<SingleProduct />} />
              </Route>
            </Route>
          </Routes>
        </BrowserRouter>
      </AuthProvider>
    </>
  );
}

export default App;
