import React, { useState } from "react";
import SchedulerComponent from "../components/scheduler/SchedulerComponent";
import SearchBar from "../components/SearchBar/SearchBar";
import AppointmentDetails from "../components/AppointmentDetails/AppointmentDetails";
import InvitationComponent from '../components/invitations/InvitationComponent';

const SchedulerPage = ({
  selectedAppointment: propSelectedAppointment,
}) => {
  const [selectedAppointment, setSelectedAppointment] = useState(null);
  const [isModalOpen, setIsModalOpen] = useState(false);

  const handleAppointmentSelect = (appointment) => {
    if (appointment != null) {
      setSelectedAppointment(appointment);
      setIsModalOpen(true);
    }
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
  };

  return (
    <div>
      <h1>Scheduler Page</h1>
      <div className="scheduler">
        <SearchBar
          placeholder="Start typing a username..."
        />
        <br></br>
        <SchedulerComponent
          onSelectAppointment={handleAppointmentSelect}
        />
          <br></br>
        <InvitationComponent/>
      </div>
    </div>
  );
};

export default SchedulerPage;
