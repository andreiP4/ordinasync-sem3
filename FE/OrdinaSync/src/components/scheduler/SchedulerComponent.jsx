import React, { useState, useEffect } from 'react';
import { Calendar, momentLocalizer } from 'react-big-calendar';
import moment from 'moment';
import 'react-big-calendar/lib/css/react-big-calendar.css';
import ModalComponent from '../modal/ModalComponent';
import AppointmentForm from '../AppointmentForm/AppointemtForm';
import './SchedulerComponent.css'

const SchedulerComponent = () => {
  const [scheduleData, setScheduleData] = useState([]);
  const [token, setToken] = useState(''); // You need to set the token appropriately

  useEffect(() => {
    // Load schedule data when the component mounts
    loadSchedule();
  }, []);

  const loadSchedule = async () => {
    try {
      const response = await SchedulerService.getSchedule(token);
      setScheduleData(response.data); // Assuming the schedule data is in the response data
    } catch (error) {
      console.error("An error occurred while loading the schedule:", error);
    }
  };

  const handleAppointmentCreate = async (newAppointment) => {
    // Handle the creation of the new appointment
    // You may need to implement a separate service method for creating appointments
    try {
      // Example: await SchedulerService.createAppointment(token, newAppointment);
      console.log('Appointment created:', newAppointment);
      // Refresh the schedule after creating the appointment
      loadSchedule();
    } catch (error) {
      console.error("An error occurred while creating the appointment:", error);
    }
  };

  const handleAppointmentCancel = () => {
    // Handle the cancellation of creating a new appointment
    // You may add any necessary logic here
  };

  return (
    <div>
      <Scheduler
        data={scheduleData}
        // other scheduler props...
      />
      <AppointmentForm
        onCreate={handleAppointmentCreate}
        onCancel={handleAppointmentCancel}
      />
    </div>
  );
};

export default SchedulerComponent;