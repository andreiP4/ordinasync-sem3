import React, { useState } from "react";
import "./AppointmentDetails.css";

class AppointmentDetails extends React.Component {
  constructor(props) {
    super(props);
    let split = this.props.appointment.title.split("~");
    this.state = {
      title: split[0],
      location: split[1],
      startTime: this.props.appointment.start.toLocaleString(),
      endTime: this.props.appointment.end.toLocaleString(),
    };
  }

  render() {
    return (
      <div>
        {!closed ? (
          <div className="card">
            <div className="card-item">
              <h2>Appointment Details</h2>
              <p>Title: {this.state.title}</p>
              <p>Location: {this.state.location}</p>
              <p>Start Time: {this.state.startTime}</p>
              <p>End Time: {this.state.endTime}</p>
              <button type="button" onClick={this.props.onClose}>
                Close
              </button>
            </div>
          </div>
        ) : (
          <></>
        )}
      </div>
    );
  }
}

export default AppointmentDetails;
