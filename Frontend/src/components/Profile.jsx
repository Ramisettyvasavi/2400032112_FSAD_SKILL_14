import React, { useEffect, useState } from "react";
import Navbar from "./Navbar";
import API from "../api";
import { useNavigate } from "react-router-dom";

function Profile() {
  const [userDetails, setUserDetails] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    const storedUser = JSON.parse(localStorage.getItem("user"));
    console.log("Stored User:", storedUser);

    if (!storedUser) {
      navigate("/login");
      return;
    }

    API.get(`/profile/${storedUser.username}`)
      .then((response) => {
        console.log("Profile API Response:", response.data);

        // if backend returns direct user object
        if (response.data.username) {
          setUserDetails(response.data);
        }
        // if backend returns { message: "...", user: {...} }
        else if (response.data.user) {
          setUserDetails(response.data.user);
        }
      })
      .catch((error) => {
        console.error("Error fetching profile:", error);
      });
  }, [navigate]);

  return (
    <div>
      <Navbar />
      <div className="container">
        <h2>Profile Page</h2>

        {userDetails ? (
          <div className="profile-card">
            <p><strong>ID:</strong> {userDetails.id}</p>
            <p><strong>Username:</strong> {userDetails.username}</p>
            <p><strong>Email:</strong> {userDetails.email}</p>
          </div>
        ) : (
          <p>Loading profile...</p>
        )}
      </div>
    </div>
  );
}

export default Profile;