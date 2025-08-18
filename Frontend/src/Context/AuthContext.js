import React, { createContext, useState, useEffect } from "react";
import axiosInstance from "../Utils/axiosInstance";
import { Navigate, useNavigate } from "react-router-dom";

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
    const [user, setUser] = useState(null);
    useEffect(() => {
        
        load();
    }, []);
    const load = async () => {
            try {
                const res = await axiosInstance.get('/auth/me');
                console.log(res);
                setUser( res.data );
            }
            catch (e) {
                if (e.response?.status === 401) {
                    console.log("401 error")
                    setUser(null); // Not logged in
                } else {
                    console.error(e);
                }
            }
        }

    const login = async (email, password) => {
        try {
            const res = await axiosInstance.post('/auth/login', { email, password });
            console.log(res);
            localStorage.setItem('accessToken', res.data.accessToken);
            load();
            return true;
        }
        catch (e) {
            console.log("Invalid credentials");
            return false;
        }
    }
    const register = async (name, email, password) => {
        try {
            const res = await axiosInstance.post("/auth/register", { email, password, name });
            console.log(res);
          return  login(email, password);

        }
        catch (e) {
            console.log("Invalid credentials or User Already exists");
            return false;
        }
    }
    const logout = async () => {
        try {
            localStorage.removeItem('accessToken');
        setUser(null);
        <Navigate to={'/auth'}/>
        } catch (error) {
            console.log(error);
        }
        

    }

    return (
        <AuthContext.Provider value={{ user, login, logout, register }}>
            {children}
        </AuthContext.Provider>
    )
}