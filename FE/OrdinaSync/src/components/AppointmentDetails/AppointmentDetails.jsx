import React from "react";
import "./AppointmentDetails.css";

const AppointmentDetails = ({ appointment }) => {

  let split = appointment.title.split("~");

  return (
    <div className="card">
      <h2>Appointment Details</h2>
      <p>Title: {split[0]}</p>
      <p>Location: {split[1]}</p>
      <p>Start Time: {appointment.start.toLocaleString()}</p>
      <p>End Time: {appointment.end.toLocaleString()}</p>
    </div>
  );
};

export default AppointmentDetails;
