import React, { useState } from 'react';
import DatePicker from 'react-datepicker';
import 'react-datepicker/dist/react-datepicker.css';
import SchedulerService from '../services/SchedulerService';
import { Link } from 'react-router-dom';
import TemplateDesign from '../components/TemplateDesign';
import EventCreateComponent from '../components/CreateEvent/CreateEventComponent';

const EventCreatePage = () => {
  return(
    <TemplateDesign pageContent={<EventCreateComponent/>}/>
  );
};

export default EventCreatePage;