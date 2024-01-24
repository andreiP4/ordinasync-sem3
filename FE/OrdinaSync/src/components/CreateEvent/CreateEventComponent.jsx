import React, { useState } from 'react';
import DatePicker from 'react-datepicker';
import 'react-datepicker/dist/react-datepicker.css';
import SchedulerService from '../../services/SchedulerService';
import { Link } from 'react-router-dom';
import "./CreateEventComponent.css"

const EventCreateComponent = () => {
  const [title, setTitle] = useState("Corporate event");
  const [location, setLocation] = useState("");
  const [date, setDate] = useState(new Date());
  const [timeslot, setTimeslot] = useState("");

  const handleTitleChange = (e) => {
    setTitle(e.target.value);
  };

  const handleLocationChange = (e) => {
    setLocation(e.target.value);
  };

  const handleTimeslotChange = (e) => {
    setTimeslot(e.target.value);
  };

  const handleCreate = async () => {
    if (title && location && date && timeslot) {
      const eventData = {
        title: "Available",
        location,
        date,
        timeslot,
      };

      try {
        await SchedulerService.postSchedule(eventData, sessionStorage.getItem("accessToken"));
        alert("success");

        // Clear the form fields
        setTitle("");
        setLocation("");
        setDate(new Date());
        setTimeslot("");
      } catch (error) {
        console.error('Error creating event:', error);
      }
    }
  };

  return (
    <div className="appointment-form">
      <form>
        <h2>Make a New Appointment</h2>
        <div>
          <label>Title:</label>
          <input
            type="text"
            value={title}
            onChange={handleTitleChange}
          />
        </div>
        <div>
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
        <div>
          <label className='form-label'>Date:</label>
          <DatePicker
            selected={date}
            onChange={(date) => setDate(date)}
            showTimeSelect
            dateFormat="yyyy-MM-dd"
          />
        </div>
        <div>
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
      <Link to="/admin/register">Register new user page</Link>
    </div>
  );
};

export default EventCreateComponent;