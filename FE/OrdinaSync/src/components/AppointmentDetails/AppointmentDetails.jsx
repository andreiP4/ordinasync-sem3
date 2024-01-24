import React from "react";
import "./AppointmentDetails.css";
import SchedulerService from "../../services/SchedulerService.jsx";
import { decodeToken } from 'react-jwt';

class AppointmentDetails extends React.Component {

  token = sessionStorage.getItem("accessToken");
  decodedToken = decodeToken(this.token);

  constructor(props) {
    super(props);
    let split = this.props.appointment.title.split("~");
    this.state = {
      id: this.props.appointment.id,
      title: split[0],
      location: split[1],
      startTime: this.props.appointment.start.toLocaleString(),
      endTime: this.props.appointment.end.toLocaleString(),
      inPast: this.props.appointment.start <= new Date() && this.props.appointment.end <= new Date(),
      attendees: this.props.appointment.attendees
    };
    console.log(this.state.inPast);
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
          console.log(response.data);
          this.props.onLeave();
        }
      });
    }
  };

  render() {
    const currentUserId = this.decodedToken.userId;
    const isUserInAttendees = this.state.attendees.some(attendee => attendee.id === currentUserId);
    console.log(currentUserId);
    console.log(isUserInAttendees);
    console.log(this.state.attendees);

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
                      <button type="button" onClick={this.props.onClose}>
                        Close
                      </button>
                    </div>
                    {this.state.inPast === false && (
                        <div className="div2">
                          {isUserInAttendees ? (
                              <button type="button" onClick={this.handleLeaveClick}>
                                Leave
                              </button>
                          ) : (
                              <button type="button" onClick={this.handleJoinClick}>
                                Join
                              </button>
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