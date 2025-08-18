import React, { useEffect, useState } from 'react'
import axios from 'axios'
import { Link, useParams } from 'react-router-dom'
import "./DomainProduct.css"
import axiosInstance from '../../Utils/axiosInstance'
const DomainProoduct = () => {
    const { product } = useParams();
    const [resultData, setResultData] = useState([]);
    console.log(product);
    useEffect(() => {
        const fetchProducts = async () => {
            const res = await axiosInstance.get(`/api/get/${product}`)
            const data = await res.data;
            setResultData(data);
            console.log(data);
        }
        fetchProducts();
    }, [])
    return (
        <div className='card-grid'>
            {
                resultData.length > 0 && resultData.map((data) => (

                    <div className="custom-card" key={data.id}>
                        <div className="card-image">
                            <img src={data.url} alt={"Product-image"} />
                        </div>
                        <div className="card-content">
                            <h2>{data.name}</h2>
                            <p>₹{data.price}</p>
                            <Link to={`/products/${product}/${data.id}`} className='link'><button className='buy-btn'>Explore</button></Link>
                        </div>
                    </div>

                ))
            }
        </div>
    )
}

export default DomainProoduct