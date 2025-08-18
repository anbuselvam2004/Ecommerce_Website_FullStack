import React from "react";
//import imageDataSet from "../../Datasets/HomePageData";
import "./Home.css";
import { Link, Navigate, useNavigate } from "react-router-dom";
import axios from "axios";
import { useState } from "react";
import axiosInstance from "../../Utils/axiosInstance";

const Home = () => {
  const [currentIndex, setCurrentIndex] = React.useState(0);
  //  const prevIndex = (currentIndex - 1 + imageDataSet.length) % imageDataSet.length;
  //const nextIndex = (currentIndex + 1) % imageDataSet.length;
  const navigate=useNavigate();
  const intervalRef = React.useRef(null);
  const [imageDataSet, setImageDataSet] = useState([]);

  React.useEffect(() => {
  fetchScrollImages();
}, []);

React.useEffect(() => {
  if (imageDataSet.length > 0) {
    startInterval();
  }
  return () => stopInterval();
}, [imageDataSet]);
  const fetchScrollImages = async () => {
    try{
    const res = await axiosInstance.get("/api/get");
    const data = await res.data;
    setImageDataSet(data);
    console.log(data);
    }
    catch(e){
      navigate("/auth");
      console.log("protected")
    }

    
  }
  function stopInterval() {
    clearInterval(intervalRef.current);
  }

  function startInterval() {
    intervalRef.current = setInterval(() => {
      setCurrentIndex((prev) => (prev + 1) % imageDataSet.length);
    }, 2500);
  }

  function slideCarousel(index) {
    setCurrentIndex(index);
  }

  return (
    <div className="Home-container">

      <div className="text-container">
        <h1>
          Welcome to Trendify Store
        </h1>
        <p >
          Discover the latest trends in sportswear and accessories.
          Shop your favorite brands, enjoy exclusive offers, and experience a seamless online shopping journey.
          Quality and style delivered to your doorstep.
        </p>
      </div>

      {imageDataSet.length > 0 &&
        <div className="carousel-container">
          {/* Previous Card */}
          <div
            className="carousel-card carousel-unselected"
            onClick={() => slideCarousel((currentIndex - 1 + imageDataSet.length) % imageDataSet.length)}
          >
            <img src={imageDataSet[(currentIndex - 1 + imageDataSet.length) % imageDataSet.length]?.url} alt="Previous" className="card-img" />
            <div className="card-overlay">
              <h3>{imageDataSet[(currentIndex - 1 + imageDataSet.length) % imageDataSet.length]?.name}</h3>
            </div>
          </div>

          {/* Main Card */}
          <div className="carousel-card carousel-selected">
            <img src={imageDataSet[currentIndex]?.url} alt="Main" className="card-img" />
            <div className="card-overlay">
              <h2>{imageDataSet[currentIndex]?.name}</h2>
              <button className="buy-now-btn"><Link to={`/products/${imageDataSet[currentIndex]?.name}`} className="buy-now-link">Buy now</Link></button>
            </div>
          </div>

          {/* Next Card */}
          <div
            className="carousel-card carousel-unselected"
            onClick={() => slideCarousel((currentIndex + 1) % imageDataSet.length)}
          >
            <img src={imageDataSet[(currentIndex + 1) % imageDataSet.length]?.url} alt="Next" className="card-img" />
            <div className="card-overlay">
              <h3>{imageDataSet[(currentIndex + 1) % imageDataSet.length]?.name}</h3>
            </div>
          </div>
        </div>
      }
      <div className="bottom-cont">
        <h4>To explore more about the products please visit the products section, it provides you the lots of new products that you may be never used in you life time, it is a website designed and developed to provide you the good quality of new products to the consumers. Please click the above button to explore more...</h4>
      </div>
      <div className="bottom-btn">
        <button className="Shop-now-btn"><Link to={"/products"} className="link">Shop Now</Link></button>
      </div>
    </div>
  );
};

export default Home;
