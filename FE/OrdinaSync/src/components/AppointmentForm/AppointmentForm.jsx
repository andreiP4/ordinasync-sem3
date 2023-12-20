import React, { useState } from "react";
import "./AppointmentForm.css";
import SchedulerService from "../../services/SchedulerService";

class AppointmentForm extends React.Component {
  constructor(props) {
    super(props);
    let date = this.props.slot.start;
    let dateString = ('0' + date.getDate()).slice(-2) + '-' + ('0' + (date.getMonth()+1)).slice(-2) + '-' + date.getFullYear();
    this.state = {
      title: "Available",
      location: "",
      date: date,
      dateString: dateString,
      timeslot: "",
    };
  }

  token = localStorage.getItem("accessToken");

  handleTitleChange = (e) => {
    this.setState({ title: e.target.value });
  };

  handleLocationChange = (e) => {
    this.setState({ location: e.target.value});
  };

  handleTimeslotChange = (e) => {
    this.setState({ timeslot: e.target.value });
  };

  handleCreate = () => {
    const { title, location, date, timeslot } = this.state;

    if (title && location && date && timeslot) {
      SchedulerService.postSchedule(this.state, this.token).then((response) => {
        if (response.status == 200) {
          const newAppointment = response.data;
          // Call the parent component's onCreate prop to handle the new appointment
          this.props.onCreate(newAppointment);

          // Clear the form fields
          this.setState({
            title: "",
            location: "",
            date: "",
            timeslot: "",
          });
        }
      });

      this.props.onCreate({ title, location, date, timeslot });
      this.setState({ title: "", location: "", date: "", timeslot: "", dateString: "" });
    }
  };

  render() {
    return (
      <div className="appointment-form">
        <form>
          <h2>Make a New Appointment</h2>
          <div>
            <label>Title:</label>
            <input
              type="text"
              value={this.state.title}
              onChange={this.handleTitleChange}
            />
          </div>
          <div>
            <label>Location:</label>
            <select value={this.state.location} onChange={this.handleLocationChange}>
              <option value="">Select a location</option>
              <option value="0">Office 1</option>  
              <option value="1">Office 2</option>
              <option value="2">Office 3</option>
              <option value="3">Office 4</option>
              <option value="4">Office 5</option>
            </select>
          </div>
          <div>
            <label>Date:</label>
            <input
              type="text" 
              value={this.state.dateString}
              readOnly
            />
          </div>
          <div>
            <label>Period:</label>
            <select value={this.state.timeslot} onChange={this.handleTimeslotChange}>
              <option value="">Select a timeslot</option>
              <option value="0">Morning</option>  
              <option value="1">Afternoon</option>
              <option value="2">All Day</option>
            </select>
          </div>
          <div>
            <button type="button" onClick={this.handleCreate}>
              Create
            </button>
            <button type="button" onClick={this.props.onCancel}>
              Cancel
            </button>
          </div>
        </form>
      </div>
    );
  }
}

export default AppointmentForm;
