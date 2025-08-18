import React, { useContext } from "react";
import { AuthContext } from "../Context/AuthContext";
import { Navigate } from "react-router-dom";

const AuthController=()=>{
    const{user}=useContext(AuthContext);

    if(user) return <Navigate to={'/profile'}/>
}