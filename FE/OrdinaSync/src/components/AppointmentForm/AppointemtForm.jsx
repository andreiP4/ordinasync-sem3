import React, { useState } from 'react';
import './AppointmentForm.css';

class AppointmentForm extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      title: '',
      owner: '',
      location: '',
      startTime: '',
      endTime: '',
    };
  }

  handleTitleChange = (e) => {
    this.setState({ title: e.target.value });
  };

  handleOwnerChange = (e) => {
    this.setState({ owner: e.target.value });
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
    const { title, owner, location, startTime, endTime } = this.state;
    if (title && owner && location && startTime && endTime) {
      // Send a POST request to your backend API to create the appointment
      // Implement the API call here

      // Once the appointment is successfully created, handle it in the SchedulerComponent

      this.props.onCreate({ title, owner, location, startTime, endTime });
      this.setState({ title: '', owner: '', location: '', startTime: '', endTime: '' });
    }
  }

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
            <label>Owner:</label>
            <input
              type="text"
              value={this.state.owner}
              onChange={this.handleOwnerChange}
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
