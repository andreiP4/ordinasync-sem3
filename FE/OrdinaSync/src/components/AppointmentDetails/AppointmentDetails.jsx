import React from "react";
import "./AppointmentDetails.css";
import SchedulerService from "../../services/SchedulerService.jsx";
import {decodeToken} from 'react-jwt';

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
    };
    console.log(this.state.inPast);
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
              <div className="parent">
                <div className="div1">
                  <button type="button" onClick={this.props.onClose}>
                    Close
                  </button>
                </div>
                {this.state.inPast === false &&
                <div className="div2">
                  <button type="button" onClick={this.handleButtonClick}>
                    Join
                  </button>
                </div>
                }
              </div>
            </div>
          </div>
        ) : (
          <></>
        )}
      </div>
    );
  }

  handleButtonClick = () => {
    const currentUserId = this.decodedToken.userId;
    const calendarId = this.state.id;
    if (this.state.id) {
      SchedulerService.joinSchedule({calenderItemId: calendarId, userid: currentUserId}, this.token).then((response) => {
        if (response.status == 200) {
          //navigate("/scheduler")
          const newJoin = response.data;

          // Call the parent component's onCreate prop to handle the new appointment
          this.props.onCreate(newJoin);

          // Clear the form fields
          this.setState({
            id: this.state.id,
            userid: currentUserId,
          });
        }
      });

      this.props.onCreate({id: this.state.id, userid: currentUserId});
    }
  };
}

export default AppointmentDetails;
