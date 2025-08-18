import axios from 'axios';
import React, { useState, useEffect, useContext } from 'react';
import { useParams } from 'react-router-dom';
import './Singleproduct.css';
import axiosInstance from '../../Utils/axiosInstance';
import { AuthContext } from '../../Context/AuthContext';

const SingleProduct = () => {
    const { user } = useContext(AuthContext);
    const { product, id } = useParams();
    const [resultSet, setResultSet] = useState(null);

    useEffect(() => {
        fetchProduct();
    }, []);

    const fetchProduct = async () => {
        const res = await axiosInstance.get(`/api/get/${product}/${id}`);
        const data = await res.data;
        setResultSet(data);
    };

    if (!resultSet) {
        return <div className="loading">Loading product...</div>;
    }

    const handleAddToCart = async () => {
        const cartData = {
            email: user.username,
            name: resultSet.name,
            id: resultSet.id
        }
        console.log(cartData);
        const res = await axiosInstance.post('/addtocart', cartData);
        const data = await res.data;
        console.log(data);
    }
    return (
        <div className="product-page">
            <div className="product-image-container">
                <img src={resultSet.url} alt={`${resultSet.name}-image`} className="product-image" />
            </div>

            <div className="product-details">
                <h1 className="product-name">{resultSet.name}</h1>
                <h2 className="product-price">₹{resultSet.price}</h2>
                <p className="product-features">{resultSet.features}</p>
                <p className="product-description">{resultSet.description}</p>

                <div className="button-group">
                    <button className="add-to-cart-btn" onClick={handleAddToCart}>Add to Cart</button>
                    <button className="buy-now-btn">Buy Now</button>
                </div>
            </div>
        </div>
    );
};

export default SingleProduct;
