import React, { useState } from 'react';
import './AppointmentForm.css';

const AppointmentForm = ({ onCreate, onCancel }) => {
  const [title, setTitle] = useState('');
  const [date, setDate] = useState('');
  const [time, setTime] = useState('');

  const handleCreate = () => {
    // Convert date and time to a full ISO date-time string
    const dateTime = `${date}T${time}`;
    
    // Create the appointment object with title and start date-time
    const appointment = {
      title: title,
      start: new Date(dateTime),
    };

    // Call the provided onCreate function to create the appointment
    onCreate(appointment);

    // Clear the form fields
    setTitle('');
    setDate('');
    setTime('');
  };

  return (
    <div>
      <h2>Create Appointment</h2>
      <form>
        <div>
          <label>Title:</label>
          <input type="text" value={title} onChange={(e) => setTitle(e.target.value)} />
        </div>
        <div>
          <label>Date:</label>
          <input type="date" value={date} onChange={(e) => setDate(e.target.value)} />
        </div>
        <div>
          <label>Time:</label>
          <input type="time" value={time} onChange={(e) => setTime(e.target.value)} />
        </div>
        <div>
          <button type="button" onClick={handleCreate}>Create</button>
          <button type="button" onClick={onCancel}>Cancel</button>
        </div>
      </form>
    </div>
  );
};

export default AppointmentForm;
