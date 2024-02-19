import { useState } from "react";
import React from "react";
import "./AppointmentDetails.css";
import SchedulerService from "../../services/SchedulerService.jsx";
import { decodeToken } from "react-jwt";
import InviteSearchBar from "../SearchBar/InviteSearchBar";
class AppointmentDetails extends React.Component {
  token = sessionStorage.getItem("accessToken");
  decodedToken = decodeToken(this.token);

  constructor(props) {
    super(props);
    let split = this.props.appointment.title.split("~");
    this.state = {
      id: this.props.appointment.id,
      title: split[0],
      location: this.props.appointment.location,
      startTime: this.props.appointment.start.toLocaleString(),
      endTime: this.props.appointment.end.toLocaleString(),
      inPast:
        this.props.appointment.start <= new Date() &&
        this.props.appointment.end <= new Date(),
      attendees: this.props.appointment.attendees,
      ownerId: this.props.appointment.ownerId,
      isEvent: this.props.appointment.isEvent,
    };
  }

  handleJoinClick = () => {
    const currentUserId = this.decodedToken.userId;
    const calendarId = this.state.id;

    if (this.state.id) {
      SchedulerService.joinSchedule(
        { calenderItemId: calendarId, userid: currentUserId },
        this.token
      ).then((response) => {
        if (response.status === 200) {
          //const newJoin = response.data;
          this.setState({
            id: this.state.id,
            userid: currentUserId,
          });
          this.props.onClose();
        }
      });
    }
  };

  handleLeaveClick = () => {
    const currentUserId = this.decodedToken.userId;
    const calendarId = this.state.id;
    if (this.state.id) {
      SchedulerService.leaveSchedule(
        { calenderItemId: calendarId, userid: currentUserId },
        this.token
      ).then((response) => {
        if (response.status === 200) {
          if (!this.state.isEvent) this.props.onLeave();
          this.props.onClose();
        }
      });
    }
  };

  render() {
    const currentUserId = this.decodedToken.userId;
    const isUserInAttendees = this.state.attendees.some(
      (attendee) => attendee.id === currentUserId
    );

    return (
      <div>
        {!this.props.closed ? (
          <div className="card">
            <div className="card-item align-items-center">
              <h2>Appointment Details</h2>
              <p>Title: {this.state.title}</p>
              <p>Location: {this.state.location}</p>
              <p>Start Time: {this.state.startTime}</p>
              <p>End Time: {this.state.endTime}</p>

              {/* Display attendees */}
              <div style={{ maxWidth: "100%", width: "75%", paddingBottom: "10px" }}>
                <p style={{textAlign: "center"}}>Attendees:</p>
                <div
                  style={{
                    overflowY: "auto",
                    maxHeight: "100px",
                    maxWidth: "100%",
                    paddingRight: "20px",
                  }}
                >
                  {this.state.attendees.map((attendee) => (
                    <p key={attendee.id}>{attendee.username}</p>
                  ))}
                </div>
              </div>

              {this.state.inPast === false &&
                this.state.ownerId === currentUserId && (
                  <div className="align-items-center mx-auto">
                    <InviteSearchBar
                      attendees={this.state.attendees}
                      event={this.state.id}
                    />
                  </div>
                )}

              {this.state.inPast === false && (
                <div className="d-inline-flex justify-content-center mx-auto">
                  <button
                    type="button"
                    style={{ backgroundColor: "gray", marginRight: 20 }}
                    onClick={this.props.onClose}
                  >
                    Close
                  </button>
                  {isUserInAttendees ? (
                    <button
                      type="button"
                      style={{
                        backgroundColor: "red",
                        marginLeft: 20,
                        marginRight: 20,
                      }}
                      onClick={this.handleLeaveClick}
                    >
                      Leave
                    </button>
                  ) : (
                    <button
                      type="button"
                      style={{ marginLeft: 20, marginRight: 20 }}
                      onClick={this.handleJoinClick}
                    >
                      Join
                    </button>
                  )}
                </div>
              )}
              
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
