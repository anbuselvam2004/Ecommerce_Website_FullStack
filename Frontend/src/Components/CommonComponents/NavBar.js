import React, { useContext } from 'react';
import { Link } from "react-router-dom";
import "./NavBar.css";
import { AuthContext } from '../../Context/AuthContext';
const NavBar = () => {
    const { user } = useContext(AuthContext);
    return (
        <nav className="custom-navbar">
            <div className="navbar-container">
                <Link className="brand" to="/">SuperMart</Link>

                <input type="checkbox" id="menu-toggle" className="menu-toggle" />
                <label htmlFor="menu-toggle" className="menu-icon">&#9776;</label>

                <ul className="nav-links">
                    <li><Link to="/">Home</Link></li>
                    <li><Link to="/products">Products</Link></li>
                    <li><Link to="/contact">Cart</Link></li>
                    <li><Link to="/auth">Profile</Link></li>
                </ul>
            </div>
        </nav>
    )
}

export default NavBar