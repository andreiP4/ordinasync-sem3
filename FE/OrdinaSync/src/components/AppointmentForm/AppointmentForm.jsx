import React, { useState } from "react";
import "./AppointmentForm.css";
import SchedulerService from "../../services/SchedulerService";

class AppointmentForm extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      title: "",
      location: "",
      startTime: "",
      endTime: "",
    };
  }

  token = localStorage.getItem("accessToken");

  handleTitleChange = (e) => {
    this.setState({ title: e.target.value });
  };

  handleLocationChange = (e) => {
    this.setState({ location: e.target.value });
  };

  handleStartTimeChange = (e) => {
    this.setState({ startTime: e.target.value });
  };

  handleEndTimeChange = (e) => {
    this.setState({ endTime: e.target.value });
  };

  handleCreate = () => {
    const { title, location, startTime, endTime } = this.state;

    if (title && location && startTime && endTime) {
      SchedulerService.postSchedule(this.state, this.token).then((response) => {
        if (response.status == 200) {
          //navigate("/scheduler")
          const newAppointment = response.data;

          // Call the parent component's onCreate prop to handle the new appointment
          this.props.onCreate(newAppointment);

          // Clear the form fields
          this.setState({
            title: "",
            location: "",
            startTime: "",
            endTime: "",
          });
        }
      });

      this.props.onCreate({ title, location, startTime, endTime });
      this.setState({ title: "", location: "", startTime: "", endTime: "" });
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
            <input
              type="text"
              value={this.state.location}
              onChange={this.handleLocationChange}
            />
          </div>
          <div>
            <label>Start Time:</label>
            <input
              type="datetime-local"
              value={this.state.startTime}
              onChange={this.handleStartTimeChange}
            />
          </div>
          <div>
            <label>End Time:</label>
            <input
              type="datetime-local"
              value={this.state.endTime}
              onChange={this.handleEndTimeChange}
            />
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
