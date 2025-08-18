// import React, { useContext, useEffect, useState } from 'react'
// import axiosInstance from '../../Utils/axiosInstance'
// import { AuthContext } from '../../Context/AuthContext';

// const Cart = () => {
//   const [dataSet, setDataSet] = useState([]);
//   const { user } = useContext(AuthContext);
//   console.log(user);
//   useEffect(() => {

//       fetchcartDetails();


//   }, [user])
//   const fetchcartDetails = async () => {
//     const res = await axiosInstance.get('/addtocart', {
//       params: { email: user.username }
//     });
//     const data = await res.data
//     console.log(data);
//     setDataSet(data);
//   }
//   return (
//     <div className="product-page">
//       <div className="product-image-container">
//         <img src={dataSet.url} alt={`${dataSet.name}-image`} className="product-image" />
//       </div>

//       <div className="product-details">
//         <h1 className="product-name">{dataSet.name}</h1>
//         <h2 className="product-price">₹{dataSet.price}</h2>
//         <p className="product-features">{dataSet.features}</p>
//         <p className="product-description">{dataSet.description}</p>

//         <div className="button-group">
//           <button className="buy-now-btn">Buy Now</button>
//         </div>
//       </div>
//     </div>
//   )
// }

// export default Cart






import React, { useContext, useEffect, useState } from 'react';
import axiosInstance from '../../Utils/axiosInstance';
import { AuthContext } from '../../Context/AuthContext';

const Cart = () => {
  const [dataSet, setDataSet] = useState([]); // null instead of []
  const { user } = useContext(AuthContext);

  useEffect(() => {
    if (user) {  // only fetch when user is available
      fetchcartDetails();
    }
  }, [user]);

  const fetchcartDetails = async () => {
    try {
      const res = await axiosInstance.get('/addtocart', {
        params: { email: user.username }
      });
      const data = res.data;
      console.log("Cart Data:", data);
      setDataSet(data);
    } catch (error) {
      console.error("Error fetching cart:", error);
    }
  };

  if (!user) {
    return <h2 style={{ textAlign: "center" }}>Please login to view your cart.</h2>;
  }

  if (!dataSet) {
    return <h2 style={{ textAlign: "center" }}>Loading cart...</h2>;
  }

  return (
    <>
    {
      dataSet.length > 0 && dataSet.map((dataSet1) =>(
        <div className="product-page">
          <div className="product-image-container">
            <img src={dataSet1.url} alt={`${dataSet1.name}-image`} className="product-image" />
          </div>

          <div className="product-details">
            <h1 className="product-name">{dataSet1.name}</h1>
            <h2 className="product-price">₹{dataSet1.price}</h2>
            <p className="product-features">{dataSet1.features}</p>
            <p className="product-description">{dataSet1.description}</p>

            <div className="button-group">
              <button className="buy-now-btn">Buy Now</button>
            </div>
          </div>
        </div>
      )
      )
    }
    
</>
  );
};

export default Cart;
