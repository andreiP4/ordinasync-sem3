import React, { useState, useEffect, useRef } from "react";
import moment from "moment";
import { Calendar, momentLocalizer } from "react-big-calendar";
import "react-big-calendar/lib/css/react-big-calendar.css";
import ModalComponent from "../modal/ModalComponent";
import AppointmentForm from "../AppointmentForm/AppointmentForm";
import "./SchedulerComponent.css";
import SchedulerService from "../../services/SchedulerService";
import AppointmentDetails from "../AppointmentDetails/AppointmentDetails";
import EventsService from "../../services/EventsService";

const localizer = momentLocalizer(moment);

const SchedulerComponent = ({ userId, onSelectAppointment }) => {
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
  const [isSchedule, setIsSchedule] = useState(true);
  const [selectedAppointment, setSelectedAppointment] = useState(null); // New state to store the selected appointment

  const token = localStorage.getItem("accessToken");

  useEffect(() => {
    if (startTime !== "" && endTime !== "") {

      if(!isSchedule){//show shifts

        if (userId === "") {
          SchedulerService.getOwnSchedule(token, startTime, endTime).then(
            (response) => {
              //translate response to expected big calender format:
              // Event {
              //   title: string,
              //   start: Date,
              //   end: Date,
              //   allDay?: boolean
              //   resource?: any,
              // }
              let newEvents = response.data.calenderItems.map(
                ({ id, ownerId, title, location, startTime, endTime }) => ({
                    id: id,
                  title: title + " ~ " + location,
                  start: new Date(startTime),
                  end: new Date(endTime),
                })
              );
              setEvents([...newEvents]);
            }
          );
        } else {
          SchedulerService.getUserSchedule(
            userId,
            token,
            startTime,
            endTime
          ).then((response) => {
            let newEvents = response.data.calenderItems.map(
              ({ id, ownerId, title, location, startTime, endTime}) => ({
                  id: id,
                title: title + " ~ " + location,
                start: new Date(startTime),
                end: new Date(endTime),
              })
            );
            setEvents([...newEvents]);
          });
        }

      }
      else{//show events
        EventsService.getCorporateEvents(token, startTime, endTime).then(
          (response) => {
            let newEvents = response.data.eventItems.map(
              ({ id, ownerId, title, location, startTime, endTime }) => ({
                id: id,
                title: title + " ~ " + location,
                start: new Date(startTime),
                end: new Date(endTime),
              })
            );
            setEvents([...newEvents]);
          }
        )
      }
      
    }
  }, [userId, startTime, endTime, isSchedule]);

  const onRangeChange = (range) => {
    console.log("Range changed");
  };

  const handleSelectSlot = (slotInfo) => {
    // Store the selected slot information
    setSelectedSlot(slotInfo);

    // Open the modal when a slot is clicked
    setIsModalOpen(true);
  };

  const handleChangeLook = () => {
    //change look from shifts to events
    setIsSchedule(!isSchedule);
  }

  const handleAppointmentCreate = (appointment) => {
    // Close the modal
    setIsModalOpen(false);

    // Update the events state with the newly created appointment
    setEvents((prevEvents) => [
      ...prevEvents,
      {
        title: appointment.title + " ~ " + appointment.location,
        start: new Date(appointment.startTime),
        end: new Date(appointment.endTime),
      },
    ]);
  };

  const handleCloseModal = () => {
    // Close the modal without creating an appointment
    setIsModalOpen(false);

    setSelectedAppointment(null);
  };

  const handleAppointmentClick = (event) => {
    // Store the selected appointment information
    setSelectedAppointment(event);

    setIsModalOpen(true);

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
        {/*new*/}
        {/*<MyAgenda events={events} onButtonClick={handleButtonClick}/>*/}
        {/*//new*/}
      <ModalComponent
        isOpen={isModalOpen}
        onRequestClose={handleCloseModal}
        onAppointmentCreate={handleAppointmentCreate}
      >
        {selectedAppointment ? (
          <AppointmentDetails
            appointment={selectedAppointment}
            onCreate={handleCloseModal}
            onClose={handleCloseModal}
          />
        ) : (
          <AppointmentForm
            onCreate={handleAppointmentCreate}
            onCancel={handleCloseModal}
          />
        )}
      </ModalComponent>
      <button onClick={handleChangeLook}>Change look</button>
    </div>
  );
};

/*new*/
// const MyAgenda = ({events, onButtonClick}) => (
//     <div>
//         {events.map(event => (
//             <div key={event.id} style={{display: 'flex', justifyContent: 'space-between', marginBottom: 10}}>
//                 <div>
//                     <p>{event.location}</p>
//                 </div>
//                 <div>
//                     <strong>{event.title}</strong>
//                 </div>
//                 {/* Your additional column content goes here */}
//                 <div>
//                     <button onClick={() => onButtonClick(event)}>Your Button</button>
//                 </div>
//             </div>
//         ))}
//     </div>
// );
/*new*/


// const handleButtonClick = (event) => {
//     // Handle button click for the specific event
//     console.log("F:", event);
//     // Add your custom logic here
// };

export default SchedulerComponent;
