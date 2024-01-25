import React, { useState } from "react";
import SchedulerComponent from "../scheduler/SchedulerComponent";
import SearchBar from "../SearchBar/SearchBar";
import InvitationComponent from "../invitations/InvitationComponent";
import { useParams } from "react-router-dom";
import { decodeToken } from "react-jwt";

const SchedulerPageContent = ({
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

  const token = sessionStorage.getItem("accessToken");
  const decodedToken = decodeToken(token);
  const ownUsername = decodedToken.sub;
  const { username } = useParams();

  return (
    <div>
      <h1 className="text-center mb-3">
        {username === ownUsername ? `Your schedule` : `${username}'s Schedule`}
      </h1>
      <div className="scheduler">
        <SearchBar placeholder="View someone else's schedule..." />
        <br></br>
        <SchedulerComponent onSelectAppointment={handleAppointmentSelect} />
        <br></br>
        <InvitationComponent />
      </div>
    </div>
  );
};

export default SchedulerPageContent;
