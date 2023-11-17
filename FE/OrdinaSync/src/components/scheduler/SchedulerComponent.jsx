import React, { useState, useEffect } from 'react';
import { Calendar, momentLocalizer } from 'react-big-calendar';
import moment from 'moment';
import 'react-big-calendar/lib/css/react-big-calendar.css';
import ModalComponent from '../modal/ModalComponent';
import AppointmentForm from '../AppointmentForm/AppointemtForm';
import './SchedulerComponent.css'
import SchedulerService from '../../services/SchedulerService';
import dates from 'react-big-calendar/lib/utils/dates';

const localizer = momentLocalizer(moment);

const SchedulerComponent = ({userId}) => {
  const [events, setEvents] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [startTime, setStartTime] = useState("")
  const [endTime, setEndTime] = useState("")
  const [selectedSlot, setSelectedSlot] = useState(null);

  const token = localStorage.getItem("accessToken");


  useEffect(() => {

    if(startTime !== "" && endTime !== ""){
      if(userId === "") {
        SchedulerService.getOwnSchedule(token, startTime, endTime)
        .then((response) => {
          //translate response to expected big calender format:
          // Event {
          //   title: string,
          //   start: Date,
          //   end: Date,
          //   allDay?: boolean
          //   resource?: any,
          // }
          let newEvents = response.data.calenderItems.map(({id, ownerId, title, location, startTime, endTime}) => ({title: title + " ~ " + location, start: startTime, end: endTime }));
          setEvents(newEvents);
        })
      }
      else {
        SchedulerService.getUserSchedule(userId, token, startTime, endTime)
        .then((response) => {
          let newEvents = response.data.map(({id, ownerId, title, location, startTime, endTime}) => ({title: title + " ~ " + location, start: startTime, end: endTime }));
          setEvents(newEvents);
        })
      }
      //console.log(events)
    }


  },[startTime,endTime])

  useEffect(() => {
    let date = new Date()
    let start = moment(date).startOf('month').startOf('week').toISOString()
    let startTimeString = start.substring(0, start.length-5)
    let end = moment(date).endOf('month').endOf('week').toISOString()
    let endTimeString = end.substring(0, end.length-5)

    setEndTime(currentendtime => {return endTimeString})
    setStartTime(currentstarttime => {return startTimeString})

  },[events])


  const onRangeChange= (range) => {
    console.log(range)
  }

  const handleSelectSlot = (slotInfo) => {
    // Store the selected slot information
    setSelectedSlot(slotInfo);

    // Open the modal when a slot is clicked
    setIsModalOpen(true);
  };

  // const handleNavigate = async (newDate, view, action) => {
  //   // 'newDate' is the new date being navigated to
  //   // 'view' is the current view ('month', 'week', 'day', etc.)
  //   // 'action' is the navigation action ('NEXT', 'PREV', 'TODAY', 'DATE')

  //   if (view === 'month' && (action === 'TODAY' || action === 'DATE')) {
  //     // Extract the start and end dates of the currently displayed month
      
  //     const startOfMonth = moment(newDate).startOf('month');
  //     const endOfMonth = moment(newDate).endOf('month');

  //     setRequestBody(startOfMonth, endOfMonth)

  //     console.log('Start of month:', startOfMonth.toDate());
  //     console.log('End of month:', endOfMonth.toDate());

  //     // Fetch schedule data for the current month
  //     const token = ''; // Replace with your authentication token
  //     try {
  //       const response = await SchedulerService.getSchedule(token, startOfMonth, endOfMonth);
  //       setScheduleData(response.data);
  //     } catch (error) {
  //       console.error('Error fetching schedule data:', error);
  //     }
  //   }

  //   // Update the selected month in the state
  //   setSelectedMonth(moment(newDate));
  // };

  const handleAppointmentCreate = (appointment) => {
    // Add the appointment to the events array or save it to the data source
    //setEvents([...events, appointment]);

    // Close the modal
    setIsModalOpen(false);
  };

  const handleCloseModal = () => {
    // Close the modal without creating an appointment
    setIsModalOpen(false);
  };

  return (
    <div style={{ height: '600px' }}>
      <Calendar
        localizer={localizer}
        events={events}
        startAccessor="start"
        endAccessor="end"
        selectable
        onSelectSlot={handleSelectSlot}
        onNavigate={(date, view) => {
          let start, end;
        
          if (view === 'month') {
            start = moment(date).startOf('month').startOf('week')
            end = moment(date).endOf('month').endOf('week')
          }

          if (view === 'week') {
            start = moment(date).startOf('week')
            end = moment(date).endOf('week')
          }

          if (view === 'day') {
            start = moment(date).startOf('day')
            end = moment(date).endOf('day')
          }
        
          return { start, end };
        }}
      />
      <ModalComponent
        isOpen={isModalOpen}
        onRequestClose={handleCloseModal}
        onAppointmentCreate={handleAppointmentCreate}
      >
        <AppointmentForm
          onCreate={handleAppointmentCreate}
          onCancel={handleCloseModal}
        />
      </ModalComponent>
    </div>
  );
};

export default SchedulerComponent;