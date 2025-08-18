import React from "react";
import "./Footer.css";
export default function Footer() {
    return (
        <footer className="footer">
            <div className="footer-container">
                <div className="footer-section">
                    <h2 className="footer-logo">ShopEase</h2>
                    <p>Your one-stop shop for premium products with the best deals and fast delivery.</p>
                </div>

                <div className="footer-section">
                    <h3>Quick Links</h3>
                    <ul>
                        <li><a href="/">Home</a></li>
                        <li><a href="/shop">Shop</a></li>
                        <li><a href="/about">About Us</a></li>
                        <li><a href="/contact">Contact</a></li>
                    </ul>
                </div>

                <div className="footer-section">
                    <h3>Customer Support</h3>
                    <ul>
                        <li><a href="/faq">FAQs</a></li>
                        <li><a href="/returns">Returns & Refunds</a></li>
                        <li><a href="/shipping">Shipping Info</a></li>
                        <li><a href="/privacy">Privacy Policy</a></li>
                    </ul>
                </div>

                <div className="footer-section">
                    <h3>Stay Updated</h3>
                    <form className="newsletter">
                        <input type="email" placeholder="Enter your email" required />
                        <button type="submit">Subscribe</button>
                    </form>
                    <div className="social-icons">
                        <a href="#"><img src="facebook-icon.svg" alt="Facebook" /></a>
                        <a href="#"><img src="twitter-icon.svg" alt="Twitter" /></a>
                        <a href="#"><img src="instagram-icon.svg" alt="Instagram" /></a>
                    </div>
                </div>
            </div>

            <div className="footer-bottom">
                <p>© 2025 ShopEase. All rights reserved.</p>
            </div>
        </footer>
    );
}
