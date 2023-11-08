import React from 'react';
import SchedulerComponent from '../components/scheduler/SchedulerComponent';
import SearchBar from '../components/SearchBar/SearchBar';
import SearchUserService from "../services/SearchUserService.jsx";
import data from "../data.json";

const SchedulerPage = () => {
  return (
      <div>
        <h1>Scheduler Page</h1>
        <SearchBar placeholder="Start typing a username..." data={data}/>
        <br></br>
        <SchedulerComponent />
      </div>
  );
};

export default SchedulerPage;
