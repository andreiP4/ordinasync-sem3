import React, { useState } from "react";
import DatePicker from "react-datepicker";
import "react-datepicker/dist/react-datepicker.css";
import SchedulerService from "../../services/SchedulerService";
import { Link } from "react-router-dom";
import "./CreateEventComponent.css";

const EventCreateComponent = () => {
  const [title, setTitle] = useState("Corporate Event");
  const [location, setLocation] = useState("");
  const [date, setDate] = useState(new Date());
  const [timeslot, setTimeslot] = useState("");

  const handleTitleChange = (e) => {
    setTitle(e.target.value);
  };

  const handleDateChange = (e) => {
    setDate(e.target.value);
  };

  const handleLocationChange = (e) => {
    setLocation(e.target.value);
  };

  const handleTimeslotChange = (e) => {
    setTimeslot(e.target.value);
  };

  const handleCreate = () => {
    if (title && location && date && timeslot) {
      const token = sessionStorage.getItem("accessToken");
      try {
        SchedulerService.postSchedule(
          { title: title, location: location, date: date, timeslot: timeslot },
          token
        ).then((response) => {
          if (response.status === 200) {
            alert("success");
            setTitle("Corporate Event");
            setLocation("");
            setDate(new Date());
            setTimeslot("");
          }
        });
      } catch (error) {
        console.error("Error creating event:", error);
      }
    }
  };

  return (
    <div className="appointment-form">
      <form>
        <h2>Make a New Appointment</h2>
        <div className="w-100">
          <label>Title:</label>
          <input type="text" value={title} onChange={handleTitleChange} />
        </div>
        <div className="w-100">
          <label>Location:</label>
          <select value={location} onChange={handleLocationChange}>
            <option value="">Select a location</option>
            <option value="0">Office 1</option>
            <option value="1">Office 2</option>
            <option value="2">Office 3</option>
            <option value="3">Office 4</option>
            <option value="4">Office 5</option>
          </select>
        </div>
        <div className="w-100">
          <label className="form-label">Date:</label>
          <input type="date" onChange={handleDateChange} />
        </div>
        <div className="w-100">
          <label>Period:</label>
          <select onChange={handleTimeslotChange}>
            <option value="">Select a timeslot</option>
            <option value="0">Morning</option>
            <option value="1">Afternoon</option>
            <option value="2">All Day</option>
          </select>
        </div>
        <div>
          <button type="button" onClick={handleCreate}>
            Create
          </button>
        </div>
      </form>
    </div>
  );
};

export default EventCreateComponent;
