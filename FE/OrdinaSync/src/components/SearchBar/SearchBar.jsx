import React, {useEffect, useState} from "react";
import "./SearchBar.css";
import SearchIcon from '@mui/icons-material/SearchOutlined';
import CloseIcon from '@mui/icons-material/CloseOutlined';
import SearchUserService from "../../services/SearchUserService";
import SchedulerPage from "../../pages/SchedulerPage";

function SearchBar({placeholder}) {

    const [filteredData, setFilteredData] = useState([]);
    const [wordEntered, setWordEntered] = useState("");

    const token = localStorage.getItem("accessToken");

    useEffect(() => {
        SearchUserService.getUsers(token)
        .then((response) => setFilteredData(response.data))
    },[wordEntered])

    const clearInput = () => {
        setFilteredData([]);
        setWordEntered("");
    }

    // const loadSchedule = (userId) => {
    //     return (<SchedulerPage userId={userId}/>)
    // }

    return (
        <div className="search">
            <div className="searchInputs">
                <input type="text" placeholder={placeholder} value={wordEntered} onChange={(e) => setWordEntered(e.target.value)}></input>
                <div className="searchIcon">
                    {filteredData.length === 0 ? (<SearchIcon/>) : (<CloseIcon id="clearBtn" onClick={clearInput}/>
                    )}
                    </div>
            </div>
            <div className="dataResult">
                {filteredData.filter((item) => {
                    if (item.username.toLowerCase().includes(wordEntered.toLowerCase()) && wordEntered.length > 0) {
                        return item
                    }
                })
                .map((item) => {
                    return <a className="dataItem" target="_blank" key={item.id}>
                        <p>{item.username}</p>
                    </a>
                })
                }
            </div>
        </div>
    )
}

export default SearchBar