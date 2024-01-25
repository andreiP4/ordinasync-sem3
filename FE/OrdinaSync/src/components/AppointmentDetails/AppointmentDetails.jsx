import { useState } from 'react';
import React from "react";
import "./AppointmentDetails.css";
import SchedulerService from "../../services/SchedulerService.jsx";
import { decodeToken } from 'react-jwt';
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
      inPast: this.props.appointment.start <= new Date() && this.props.appointment.end <= new Date(),
      attendees: this.props.appointment.attendees,
      ownerId: this.props.appointment.ownerId,
    };
  }

  handleJoinClick = () => {
    const currentUserId = this.decodedToken.userId;
    const calendarId = this.state.id;
    if (this.state.id) {
      SchedulerService.joinSchedule({ calenderItemId: calendarId, userid: currentUserId }, this.token).then((response) => {
        if (response.status === 200) {
          const newJoin = response.data;
          this.props.onCreate(newJoin);
          this.setState({
            id: this.state.id,
            userid: currentUserId,
          });
        }
      });
    }
  };

  handleLeaveClick = () => {
    const currentUserId = this.decodedToken.userId;
    const calendarId = this.state.id;
    if (this.state.id) {
      SchedulerService.leaveSchedule({ calenderItemId: calendarId, userid: currentUserId }, this.token).then((response) => {
        if (response.status === 200) {
          this.props.onLeave();
        }
      });
    }
  };

  render() {
    const currentUserId = this.decodedToken.userId;
    const isUserInAttendees = this.state.attendees.some(attendee => attendee.id === currentUserId);

    return (
        <div>
          {!this.props.closed ? (
              <div className="card" >
                <div className="card-item">
                  <h2>Appointment Details</h2>
                  <p>Title: {this.state.title}</p>
                  <p>Location: {this.state.location}</p>
                  <p>Start Time: {this.state.startTime}</p>
                  <p>End Time: {this.state.endTime}</p>

                  {/* Display attendees */}
                  <div style={{width:"100%"}}>
                    <p>Attendees:</p>
                    <div style={{overflowY: "auto", maxHeight: "200px", width:"100%"}}>

                      {this.state.attendees.map((attendee) => (
                          <p key={attendee.id}>{attendee.username}</p>
                      ))}


                    </div>
                  </div>

                  <div className="parent">
                    <div className="div1">
                      <button type="button" style={{backgroundColor: "gray", marginRight: 20}} onClick={this.props.onClose}>
                        Close
                      </button>
                    </div>
                    {this.state.inPast === false && (
                        <div>
                          {isUserInAttendees ? (
                              <button type="button" style={{backgroundColor: "red", marginLeft: 20, marginRight: 20}} onClick={this.handleLeaveClick}>
                                Leave
                              </button>
                          ) : (
                              <button type="button" style={{marginLeft: 20, marginRight: 20}} onClick={this.handleJoinClick}>
                                Join
                              </button>
                          )}
                          {this.state.ownerId === currentUserId && (
                            <div>
                              <InviteSearchBar attendees={this.state.attendees} event={this.state.id}/>  
                            </div>
                          )}
                        </div>
                    )}
                  </div>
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