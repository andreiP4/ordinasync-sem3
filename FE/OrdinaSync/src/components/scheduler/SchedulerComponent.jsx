import React, { useState } from 'react';
import { Calendar, momentLocalizer } from 'react-big-calendar';
import moment from 'moment';
import 'react-big-calendar/lib/css/react-big-calendar.css';
import ModalComponent from '../modal/ModalComponent';
import AppointmentForm from '../AppointmentForm/AppointemtForm';
import './SchedulerComponent.css'

const localizer = momentLocalizer(moment);

const SchedulerComponent = () => {
  const [events, setEvents] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);

  const [selectedSlot, setSelectedSlot] = useState(null);

  const handleSelectSlot = (slotInfo) => {
    // Store the selected slot information
    setSelectedSlot(slotInfo);

    // Open the modal when a slot is clicked
    setIsModalOpen(true);
  };

  const handleAppointmentCreate = (appointment) => {
    // Add the appointment to the events array or save it to the data source
    setEvents([...events, appointment]);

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