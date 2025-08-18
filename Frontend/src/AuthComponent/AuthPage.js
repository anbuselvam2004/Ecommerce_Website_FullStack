import React, { useContext, useState } from "react";
import "./AuthPage.css"; // Import the CSS file
import { AuthContext } from "../Context/AuthContext";
import { Navigate, useNavigate } from "react-router-dom";

const AuthPage = () => {
    const [isLogin, setIsLogin] = useState(true);
    const [formData, setFormData] = useState({
        name: "",
        email: "",
        password: ""
    });
    const { login, register, user } = useContext(AuthContext);
    if (user) {
        console.log(user);
        return <Navigate to={'/profile'} />
    }
    const handleChange = (e) => {
        setFormData({ ...formData, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        console.log(isLogin ? "Login Data" : "Signup Data", formData);
        if (isLogin) {
            const res = await login(formData.email, formData.password);
            console.log(res);

            if (res) {
                console.log(res);
                <Navigate to={"/"} />

            }
            else {
                window.alert("Invalid credentials");
            }
        }
        else {
            const res = await register(formData.name, formData.email, formData.password);
            console.log(res);
            if (res) {
                <Navigate to={"/"} />


            }
            else {
                window.alert("user already existe or invalid credentials");
            }
        }

    };

    return (
        <div className="auth-page">
            <div className="auth-card">
                <div className="auth-card-glow"></div>

                <div className="auth-card-content">
                    <h2>{isLogin ? "Welcome Back" : "Create an Account"}</h2>

                    <form onSubmit={handleSubmit}>
                        {!isLogin && (
                            <input
                                type="text"
                                name="name"
                                placeholder="Full Name"
                                value={formData.name}
                                onChange={handleChange}
                                required
                            />
                        )}
                        <input
                            type="email"
                            name="email"
                            placeholder="Email Address"
                            value={formData.email}
                            onChange={handleChange}
                            required
                        />
                        <input
                            type="password"
                            name="password"
                            placeholder="Password"
                            value={formData.password}
                            onChange={handleChange}
                            required
                        />

                        <button type="submit">
                            {isLogin ? "Login" : "Sign Up"}
                        </button>
                    </form>

                    <p>
                        {isLogin ? "Don't have an account? " : "Already have an account? "}
                        <span
                            className="toggle-link"
                            onClick={() => setIsLogin(!isLogin)}
                        >
                            {isLogin ? "Sign Up" : "Login"}
                        </span>
                    </p>
                </div>
            </div>
        </div>
    );
};

export default AuthPage;
