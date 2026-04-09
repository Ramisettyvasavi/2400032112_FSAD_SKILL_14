import React from "react";
import Navbar from "./Navbar";

function Home() {
  const user = JSON.parse(localStorage.getItem("user"));

  return (
    <div>
      <Navbar />
      <div className="container">
        <h2>Home Page</h2>
        <p>Welcome, {user?.username}</p>
      </div>
    </div>
  );
}

export default Home;