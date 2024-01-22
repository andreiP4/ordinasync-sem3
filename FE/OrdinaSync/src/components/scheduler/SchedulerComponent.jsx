import React, { useState, useEffect, useRef } from "react";
import moment from "moment";
import { useParams, useNavigate } from "react-router-dom";
import { Calendar, momentLocalizer } from "react-big-calendar";
import "react-big-calendar/lib/css/react-big-calendar.css";
import ModalComponent from "../modal/ModalComponent";
import AppointmentForm from "../AppointmentForm/AppointmentForm";
import "./SchedulerComponent.css";
import SchedulerService from "../../services/SchedulerService";
import AppointmentDetails from "../AppointmentDetails/AppointmentDetails";
import EventsService from "../../services/EventsService";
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
  const [isSchedule, setIsSchedule] = useState(false);
  const [selectedAppointment, setSelectedAppointment] = useState(null); // New state to store the selected appointment
  const [ownUsername, setOwnUsername] = useState("");
  const {username} = useParams();
  const navigate = useNavigate();

  const token = localStorage.getItem("accessToken");

  useEffect(() => {
    setOwnUsername(decodeToken(token).sub)
    if (startTime !== "" && endTime !== "") {

      if(!isSchedule){
        if (username === ownUsername) {
          SchedulerService.getOwnSchedule(token, startTime, endTime).then(
            (response) => {
              let newEvents = response.data.calenderItems.map(({ id, ownerId, title, location, date, time }) => {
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
                  id: id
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
              let newEvents = response.data.calenderItems.map(({ id, ownerId, title, location, date, time }) => {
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
                  id: id
                }
              });
              setEvents([...newEvents]);
          });
        }

      }
      else{
        EventsService.getCorporateEvents(token, startTime, endTime).then(
          (response) => {
            let newEvents = response.data.eventItems.map(({ id, ownerId, title, location, date, time }) => {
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
                id: id
              }
            });
            setEvents([...newEvents]);
          }
        )
      }
      
    }
  }, [username, startTime, endTime, isSchedule, events]);

  const handleSelectSlot = (slotInfo) => {
    // Store the selected slot information
    setSelectedSlot(slotInfo);
    setSelectedAppointment(null);
    // Open the modal when a slot is clicked
    if (!isSchedule) setIsModalOpen(true);
  };

  const handleChangeLook = () => {
    //change look from shifts to events
    setIsSchedule(!isSchedule);
  }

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
      },
    ]);
  };

  const handleEventCreate = (appointment) => {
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
      },
    ]);
  };

  const handleCloseModal = () => {
    // Close the modal without creating an appointment
    setIsModalOpen(false);
    setSelectedSlot(null);
    setSelectedAppointment(null);
  };

  const handleAppointmentClick = (event) => {
    // Store the selected appointment information
    setSelectedAppointment(event);
    setSelectedSlot(null);
    setIsModalOpen(true);
    console.log(event);

    // Call the provided callback to inform the parent component (SchedulerPage)
    if (onSelectAppointment) {
      onSelectAppointment(event);
    }
  };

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
        onAppointmentCreate={isSchedule ? handleAppointmentCreate : handleEventCreate}
      >
        {selectedAppointment ? (
          <AppointmentDetails
            appointment={selectedAppointment}
            onCreate={handleCloseModal}
            onClose={handleCloseModal}
          />
        ) : (<></> )}
        {selectedSlot ? (
          <AppointmentForm
            slot={selectedSlot}
            isSchedule={isSchedule}
            onCreate={handleAppointmentCreate}
            onCancel={handleCloseModal}
          />
        ) : (<></> )}
      </ModalComponent>
      <button onClick={handleChangeLook}>Change look</button>
    </div>
  );
};

export default SchedulerComponent;
