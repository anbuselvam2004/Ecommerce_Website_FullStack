import React, { useContext } from 'react'
import { AuthContext } from '../Context/AuthContext'
import "./Profile.css"
import { Navigate } from 'react-router-dom';
const Profile = () => {
    const { user ,logout} = useContext(AuthContext);
    if(!user) return <Navigate to={"/auth"}/>
    console.log(user);
    return (
        <div className="profile-container">
            <div className="profile-card">
                <div className="profile-avatar">👤</div>
                <p className="profile-email">{user?.username}</p>

                <button className="logout-btn" onClick={logout}>
                    Logout
                </button>
            </div>
        </div>
    )
}

export default Profile