import React, { useEffect, useState } from "react";
import { NavLink, Link } from "react-router-dom";
import "./SearchBar.css";
import SearchIcon from "@mui/icons-material/SearchOutlined";
import CloseIcon from "@mui/icons-material/CloseOutlined";
import SearchUserService from "../../services/SearchUserService";
import SchedulerComponent from "../scheduler/SchedulerComponent";

function SearchBar({ placeholder, onSelectUser }) {
  const [filteredData, setFilteredData] = useState([]);
  const [wordEntered, setWordEntered] = useState("");

  const token = localStorage.getItem("accessToken");

  useEffect(() => {
    SearchUserService.getUsers(token).then((response) =>
      setFilteredData(response.data)
    );
  }, [wordEntered]);

  const clearInput = () => {
    setFilteredData([]);
    setWordEntered("");
  };

  const handleUserClick = (userId) => {
    onSelectUser(userId);
  };

  return (
    <div className="search">
      <div className="searchInputs">
        <input
          type="text"
          placeholder={placeholder}
          value={wordEntered}
          onChange={(e) => setWordEntered(e.target.value)}
        />
        <div className="searchIcon">
          {filteredData.length === 0 ? (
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
              wordEntered.length > 0
            ) {
              return item;
            }
          })
          .map((item) => (
            <Link
              className="dataItem"
              onClick={() => handleUserClick(item.id)}
              key={item.id}
            >
              <p>{item.username}</p>
            </Link>
          ))}
      </div>
      {/* {selectedUserId && (
        <div className="scheduleContainer">
          <SchedulerComponent userId={selectedUserId} />
        </div>
      )} */}
    </div>
  );
}

export default SearchBar;
