import React, { useState, useEffect } from "react";
import UserService from "../../services/UserService";
import "./Profile.css";
import { decodeToken } from "react-jwt";

const ProfileComponent = () => {
  const [userDetails, setUserDetails] = useState(null);
  const [isUpdating, setIsUpdating] = useState(false);
  const [oldPassword, setOldPassword] = useState("");
  const [newPassword, setNewPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");
  const [newAvatar, setNewAvatar] = useState(null);
  const [bio, setBio] = useState("");

  useEffect(() => {
    const fetchUserDetails = async () => {
      try {
        const response = await UserService.getUserDetails(
          sessionStorage.getItem("accessToken")
        );
        setUserDetails(response);
        setBio(response.bio);
      } catch (error) {
        // Handle error as needed
      }
    };

    fetchUserDetails();
  }, []);

  const handleUpdate = async () => {
    try {
      setIsUpdating(true);

      if (newPassword !== confirmPassword) {
        alert("New passwords do not match. Please enter them again.");
        return;
      }

      const accessToken = sessionStorage.getItem("accessToken");
      let decodedToken;
      if (accessToken) {
        decodedToken = decodeToken(accessToken);
      }

      const updateData = {
        oldPassword,
        password: newPassword,
        avatar: newAvatar,
        bio: bio,
      };

      const success = await UserService.updateUserDetails(
        updateData,
        sessionStorage.getItem("accessToken")
      );

      if (success) {
        alert("User data updated successfully!");
      } else {
        alert("Failed to update user data. Please try again.");
      }
    } catch (error) {
      alert(
        "An error occurred while updating user data. Please try again later."
      );
    } finally {
      setIsUpdating(false);
    }
  };

  if(!userDetails){
      return <img src='../../reload.png' className='rotate'></img>
  }

  const handleAvatarChange = (event) => {
    const file = event.target.files[0];
    const reader = new FileReader();

    reader.readAsArrayBuffer(file);

    reader.onloadend = () => {
      const arrayBuffer = reader.result;
      const byteArray = new Uint8Array(arrayBuffer);
      const byteArrayList = Array.from(byteArray);
      setNewAvatar(byteArrayList);
    };
  };

  if (!userDetails) {
    //use standard loader here (like a rotating load image)
  }

  return (
    <div className="user-details-container">
      {userDetails ? (
        <div className="user-details">
          <div className="user-header">
            <h1>User Details</h1>
            </div>
            <div className="user-info">
            <div>
              {userDetails.avatar && (
                <img
                  className="round-avatar"
                  src={`data:image/png;base64,${userDetails.avatar}`}
                  alt="User Avatar"
                />
              )}
              {!userDetails.avatar && (
                <img
                  className="round-avatar"
                  src="../../src/man.png"
                  alt="User Avatar"
                />
              )}
              <input
                type="file"
                accept="image/*"
                onChange={handleAvatarChange}
              />
            </div>
          
          
            <h3 style={{marginTop: "10px"}}>Name: {userDetails.username}</h3>
            <h3>Email: {userDetails.email}</h3>
            <label>
              Old Password:
              <input
                type="password"
                value={oldPassword}
                onChange={(e) => setOldPassword(e.target.value)}
              />
            </label>
            <label>
              New Password:
              <input
                type="password"
                value={newPassword}
                onChange={(e) => setNewPassword(e.target.value)}
              />
            </label>
            <label>
              Confirm Password:
              <input
                type="password"
                value={confirmPassword}
                onChange={(e) => setConfirmPassword(e.target.value)}
              />
            </label>
            <div className="bio-section">
              <label>
                Bio:
                <input
                  type="text"
                  value={bio}
                  onChange={(e) => setBio(e.target.value)}
                />
              </label>
            </div>
            <button onClick={handleUpdate} disabled={isUpdating} style={{marginTop: "5px"}}>
              {isUpdating ? "Updating..." : "Update User Data"}
            </button>
          </div>
        </div>
      ) : (
        <p>Loading user details...</p>
      )}
    </div>
  );
};

export default ProfileComponent;
