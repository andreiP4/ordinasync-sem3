import React, { useState } from "react";
import axios from "axios";

const EventsPage = () => {
  const [startTime, setStartTime] = useState(null);
  const [endTime, setEndTime] = useState(null);
  const [eventList, setEventList] = useState([]);

  const handleButtonClick = async () => {
    try {
      const response = await axios.get("/api/getEventItems", {
        params: { startTime, endTime },
      });

      setEventList(response.data.eventItems);
    } catch (error) {
      console.error("Error fetching events:", error);
    }
  };

  return (
    <div>
      <label>Start Time:</label>
      <input
        type="datetime-local"
        value={startTime}
        onChange={(e) => setStartTime(e.target.value)}
      />

      <label>End Time:</label>
      <input
        type="datetime-local"
        value={endTime}
        onChange={(e) => setEndTime(e.target.value)}
      />

      <button onClick={handleButtonClick}>Get Events</button>

      <h2>Event List</h2>
      <ul>
        {eventList.map((event) => (
          <li key={event.id}>
            <strong>Title:</strong> {event.title}, <strong>Location:</strong>{" "}
            {event.location}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default EventsPage;
