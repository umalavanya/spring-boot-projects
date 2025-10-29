import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import ProductList from './pages/ProductList';
import AddProduct from './pages/AddProduct';
import UserList from './pages/UserList';
import AddUser from './pages/AddUser';
import ShoppingCart from './pages/ShoppingCart';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <header className="app-header">
          <h1>Ecommerce Store</h1>
          <nav className="nav">
            <Link to="/products" className="nav-link">Products</Link>
            <Link to="/add-product" className="nav-link">Add Product</Link>
            <Link to="/users" className="nav-link">Users</Link>
            <Link to="/add-user" className="nav-link">Add User</Link>
            <Link to="/cart" className="nav-link">Cart</Link>
          </nav>
        </header>

        <main className="app-main">
          <Routes>
            <Route path="/" element={<ProductList />} />
            <Route path="/products" element={<ProductList />} />
            <Route path="/add-product" element={<AddProduct />} />
            <Route path="/users" element={<UserList />} />
            <Route path="/add-user" element={<AddUser />} />
            <Route path="/cart" element={<ShoppingCart />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;