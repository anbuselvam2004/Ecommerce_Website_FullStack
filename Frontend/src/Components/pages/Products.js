import React, { useEffect, useState } from 'react'
import "./products.css";
import { Link } from 'react-router-dom';
import axios from 'axios';
import axiosInstance from '../../Utils/axiosInstance';
const Products = () => {
      const [product,setProduct]=useState([]);
  useEffect(()=>{
    fetchcardDetails();
  },[]);
  const fetchcardDetails=async()=>{
    const res=await axiosInstance.get("/api/get");
    const data=await res.data
    setProduct(data);
  }
  return (
    <div className='prod-cont'>
      {product.length > 0 && product.map((prod) => (
        <div className="product-col" key={prod.id}>
          <div className="product-card">
            <img src={prod.url} className="product-img" alt={prod.name} />
            <div className="product-body">
              <h5 className="product-title">{prod.name}</h5>
              <div className="button-container">
                <Link to={`/products/${prod.name}`} className="product-btn">See More Products</Link>
              </div>
            </div>
          </div>
        </div>
      ))}
    </div>

  )
}

export default Products