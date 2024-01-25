import React, { useEffect, useState } from "react";
import { NavLink, Link } from "react-router-dom";
import "./InviteSearchBar.css";
import SearchIcon from "@mui/icons-material/SearchOutlined";
import CloseIcon from "@mui/icons-material/CloseOutlined";
import SearchUserService from "../../services/SearchUserService";
import InvitationService from "../../services/InvitationService";
import { decodeToken } from "react-jwt";

function InviteSearchBar({attendees, event}) {
  const [filteredData, setFilteredData] = useState([]);
  const [wordEntered, setWordEntered] = useState("");

  const token = sessionStorage.getItem("accessToken");

  useEffect(() => {
    SearchUserService.getAllUsers(token).then((response) => {
      setFilteredData(response.data)
      console.log(response.data)
    }
    );
  }, [wordEntered]);

  const clearInput = () => {
    setFilteredData([]);
    setWordEntered("");
  };

  const handleClick = (item) => {
    InvitationService.createInvitation(token, {sender: decodeToken(token).userId, receiver: item.id, event: event})
        .then((response) => {
            if (response.status === 200) {
                alert("Invitation sent successfully");
            }
            clearInput();
    })
  }

  return (
    <div className="search">
      <div className="searchInputs">
        <input
          type="text"
          placeholder="Search for someone..."
          value={wordEntered}
          onChange={(e) => setWordEntered(e.target.value)}
        />
        <div className="searchIcon">
          {filteredData.length === 0 || wordEntered == "" ? (
            <SearchIcon />
          ) : (
            <CloseIcon id="clearBtn" onClick={clearInput} />
          )}
        </div>
      </div>
      <div className="dataResult">
        {filteredData
          .filter((item) => {
            if (
              item.username.toLowerCase().includes(wordEntered.toLowerCase()) &&
              wordEntered.length > 0 && !attendees.some(attendee => attendee.id === item.id)
            ) {
              return item;
            }
          })
          .map((item) => (
            <div>
              <p>{item.username}</p>
              <button type="button" onClick={() => handleClick(item)}>
                Invite
              </button>
            </div>
          ))}
      </div>
    </div>
  );
}

export default InviteSearchBar;
