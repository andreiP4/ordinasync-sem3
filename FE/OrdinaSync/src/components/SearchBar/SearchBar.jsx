import React, { useEffect, useState } from "react";
import { NavLink, Link } from "react-router-dom";
import "./SearchBar.css";
import SearchIcon from "@mui/icons-material/SearchOutlined";
import CloseIcon from "@mui/icons-material/CloseOutlined";
import SearchUserService from "../../services/SearchUserService";

function SearchBar({ placeholder }) {
  const [filteredData, setFilteredData] = useState([]);
  const [wordEntered, setWordEntered] = useState("");

  const token = sessionStorage.getItem("accessToken");

  useEffect(() => {
    SearchUserService.getAllUsers(token).then((response) =>
      setFilteredData(response.data)
    );
  }, [wordEntered]);

  const clearInput = () => {
    setFilteredData([]);
    setWordEntered("");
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
          {filteredData.length === 0 || wordEntered == "" ? (
            <SearchIcon />
          ) : (
            <CloseIcon id="clearBtn" onClick={clearInput} />
          )}
        </div>
      </div>
      {wordEntered !== "" && (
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
                to={`/schedule/${item.username}`}
                onClick={clearInput}
              >
                <p>{item.username}</p>
              </Link>
            ))}
        </div>)}
    </div>
  );
}

export default SearchBar;
