import React, { useState, useEffect } from "react";
import moment from "moment";
import { useParams, useNavigate } from "react-router-dom";
import { Calendar, momentLocalizer } from "react-big-calendar";
import "react-big-calendar/lib/css/react-big-calendar.css";
import ModalComponent from "../modal/ModalComponent";
import AppointmentForm from "../AppointmentForm/AppointmentForm";
import "./SchedulerComponent.css";
import SchedulerService from "../../services/SchedulerService";
import AppointmentDetails from "../AppointmentDetails/AppointmentDetails";
import { decodeToken } from "react-jwt"

const localizer = momentLocalizer(moment);

const SchedulerComponent = ({ onSelectAppointment }) => {
  let date = new Date();
  let start1 = moment(date).startOf("month").startOf("week").toString();
  let start1String = start1.substring(0, start1.length - 5);
  let end1 = moment(date).endOf("month").endOf("week").toString();
  let end1String = end1.substring(0, end1.length - 5);

  const [events, setEvents] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [startTime, setStartTime] = useState(start1String);
  const [endTime, setEndTime] = useState(end1String);
  const [selectedSlot, setSelectedSlot] = useState(null);
  const [selectedAppointment, setSelectedAppointment] = useState(null); // New state to store the selected appointment
  const [ownUsername, setOwnUsername] = useState("");
  const {username} = useParams();
  const navigate = useNavigate();

  const token = sessionStorage.getItem("accessToken");

  const handleCloseModal = () => {
    // Close the modal without creating an appointment
    setIsModalOpen(false);
    setSelectedSlot(null);
    setSelectedAppointment(null);
  };

  const handleSelectSlot = (slotInfo) => {
    // Store the selected slot information
    if (slotInfo.start <= new Date() && slotInfo.end <= new Date()) {
      alert("You cannot select a date or time in the past!");
      return;
    }
    else {
      setSelectedSlot(slotInfo);
      setSelectedAppointment(null);
      // Open the modal when a slot is clicked
      setIsModalOpen(true); 
    }
    
  };

  const handleAppointmentCreate = (appointment) => {
    let startTime, endTime;
      startTime = new Date(date);
      endTime = new Date(date);
      startTime.setMinutes(0);
      startTime.setSeconds(0);
      endTime.setMinutes(0);
      endTime.setSeconds(0);
      if(appointment.time === 'MORNING') {
        startTime.setHours(9);
        endTime.setHours(13);
        
      } else if(appointment.time === 'AFTERNOON') {
        startTime.setHours(13);
        endTime.setHours(17);
        
      } else if(appointment.time === 'ALL_DAY') {
        startTime.setHours(9);
        endTime.setHours(17);
        
      }
    // Close the modal
    setIsModalOpen(false);
    // Update the events state with the newly created appointment
    setEvents((prevEvents) => [
      ...prevEvents,
      {
        title: appointment.title + " ~ " + appointment.location,
        start: startTime,
        end: endTime,
        isEvent: false,
      },
    ]);
    navigate(0);
  };

  const handleAppointmentClick = (event) => {
    // Store the selected appointment information
    setSelectedAppointment(event);
    setSelectedSlot(null);
    setIsModalOpen(true);

    // Call the provided callback to inform the parent component (SchedulerPage)
    if (onSelectAppointment) {
      onSelectAppointment(event);
    }
  };

  const handleLeaveClick = () => {
    setIsModalOpen(false);
    if (selectedAppointment) {
      // Filter out the selected appointment from the events array
      const updatedEvents = events.filter(event => event.id !== selectedAppointment.id);
      setEvents(updatedEvents);
    }
    setSelectedAppointment(null);
    setSelectedSlot(null);
  };

  useEffect(() => {
    setOwnUsername(decodeToken(token).sub)
    if (startTime !== "" && endTime !== "") {
      if (username === ownUsername) {
        SchedulerService.getOwnSchedule(token, startTime, endTime).then(
          (response) => {
            let newEvents = response.data.calenderItems.map(({ id, ownerId, attendees, title, location, date, time, isEvent }) => {
              let startTime, endTime;
              startTime = new Date(date);
              endTime = new Date(date);
              startTime.setMinutes(0);
              startTime.setSeconds(0);
              endTime.setMinutes(0);
              endTime.setSeconds(0);
              if(time === 'MORNING') {
                startTime.setHours(9);
                endTime.setHours(13);
                
              } else if(time === 'AFTERNOON') {
                startTime.setHours(13);
                endTime.setHours(17);
                
              } else if(time === 'ALL_DAY') {
                startTime.setHours(9);
                endTime.setHours(17);
                
              }
            
              return {
                title: title + " ~ " + location,
                start: startTime,
                end: endTime,
                id: id,
                isEvent: isEvent,
                attendees: attendees.map(attendee => ({
                  username: attendee.username,
                  id: attendee.id
                }))
              }
            });

            setEvents([...newEvents]);
          }
        );
      } else {
        SchedulerService.getUserSchedule(
          username,
          token,
          startTime,
          endTime
        ).then((response) => {
            let newEvents = response.data.calenderItems.map(({ id, ownerId, attendees, title, location, date, time, isEvent }) => {
              let startTime, endTime;
                startTime = new Date(date);
                endTime = new Date(date);
                startTime.setMinutes(0);
                startTime.setSeconds(0);
                endTime.setMinutes(0);
                endTime.setSeconds(0);
                if(time === 'MORNING') {
                  startTime.setHours(9);
                  endTime.setHours(13);
                  
                } else if(time === 'AFTERNOON') {
                  startTime.setHours(13);
                  endTime.setHours(17);
                  
                } else if(time === 'ALL_DAY') {
                  startTime.setHours(9);
                  endTime.setHours(17);
                  
                }
            
              return {
                title: title + " ~ " + location,
                start: startTime,
                end: endTime,
                id: id,
                isEvent: isEvent,
                attendees: attendees.map(attendee => ({
                  username: attendee.username,
                  id: attendee.id
                }))
              }
            });
            setEvents([...newEvents]);
        });
      }
    }
  }, [username, startTime, endTime]);

  return (
    <div style={{ height: "600px" }}>
      <Calendar
        localizer={localizer}
        events={events}
        startAccessor="start"
        endAccessor="end"
        selectable
        popup
        onSelectSlot={handleSelectSlot}
        onSelectEvent={handleAppointmentClick} // Handle appointment click
        onNavigate={(date, view) => {
          let start, end;

          if (view === "month") {
            start = moment(date).startOf("month").startOf("week").toString();
            end = moment(date).endOf("month").endOf("week").toString();
          }

          if (view === "week") {
            start = moment(date).startOf("week").toString();
            end = moment(date).endOf("week").toString();
          }

          if (view === "day") {
            start = moment(date).startOf("day").toString();
            end = moment(date).endOf("day").toString();
          }

          setStartTime(start);
          setEndTime(end);
        }}
      />

      <ModalComponent
        isOpen={isModalOpen}
        onRequestClose={handleCloseModal}
        onAppointmentCreate={handleAppointmentCreate}
      >
        {selectedAppointment ? (
          <AppointmentDetails
            appointment={selectedAppointment}
            onCreate={handleCloseModal}
            onLeave={handleLeaveClick}
            onClose={handleCloseModal}
          />
        ) : (<></> )}
        {selectedSlot ? (
          <AppointmentForm
            slot={selectedSlot}
            onCreate={handleAppointmentCreate}
            onCancel={handleCloseModal}
          />
        ) : (<></> )}
      </ModalComponent>
    </div>
  );
};

export default SchedulerComponent;
