import React from 'react';
import SchedulerComponent from '../components/scheduler/SchedulerComponent';
import SearchBar from '../components/SearchBar/SearchBar';
import InvitationComponent from '../components/invitations/InvitationComponent';

const SchedulerPage = ({userId}) => {
  return (
      <div>
        <h1>Scheduler Page</h1>
        <div className="scheduler">
          <SearchBar placeholder="Start typing a username..."/>
          <br></br>
          <SchedulerComponent userId={userId} />
          <br></br>
          <InvitationComponent/>
        </div>
      </div>
  );
};

export default SchedulerPage;
