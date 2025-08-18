import React from 'react'
import { Outlet } from 'react-router-dom'
import NavBar from '../CommonComponents/NavBar'
import Footer from '../CommonComponents/Footer'
const MainLayout = () => {
  return (
    <>
        <NavBar/>
            <Outlet/>
        <Footer/>
    
    </>
  )
}

export default MainLayout