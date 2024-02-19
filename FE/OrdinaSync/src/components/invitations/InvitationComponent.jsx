import React, { useEffect, useState } from 'react';
import './InvitationComponent.css';
import InvitationService from '../../services/InvitationService';
import SchedulerService from '../../services/SchedulerService';
import Logout from '../Logout';
import { Link, useNavigate } from 'react-router-dom';

const dateDiffInDays = (a, b) => {
    const _MS_PER_DAY = 1000 * 60 * 60 * 24;
    // Discard the time and time-zone information.
    const utc1 = Date.UTC(a.getFullYear(), a.getMonth(), a.getDate());
    const utc2 = Date.UTC(b.getFullYear(), b.getMonth(), b.getDate());
  
    return Math.floor((utc1 - utc2) / _MS_PER_DAY);
}
  

const InvitationComponent = () => {
    const token = sessionStorage.getItem("accessToken");

    const [invitations, setInvitations] = useState([]);
    const [upcoming, setUpcoming] = useState([]);
    const [sentOrReceived, setSentOrReceived] = useState(false);
    const [isDropdownOpen, setDropdownOpen] = useState(false);
    const navigate = useNavigate();

    useEffect(() => {
        if (sentOrReceived) {
            InvitationService.getSentInvitations(token)
            .then((response) => setInvitations(response.data.invitations))
        }
        else {
            InvitationService.getInvitations(token)
            .then((response) => setInvitations(response.data.invitations))
            SchedulerService.getUpcomingEvents(token)
            .then((response) => {
                setUpcoming(response.data.calenderItems)})
        }
    },[sentOrReceived])

    const toggleDropdown = () => {
        setDropdownOpen(!isDropdownOpen);
    };

    const handleFilter = () => {
        setSentOrReceived(!sentOrReceived)
    };

    const handleResponse = (id, status) => {
        let data = JSON.parse(`{"id": ${id}, "status": "${status}"}`)
        InvitationService.updateInvitation(token, data)
        .then(() => {
            if (sentOrReceived) {
                InvitationService.getSentInvitations(token)
                .then((response) => setInvitations(response.data.invitations))
            }
            else {
                InvitationService.getInvitations(token)
            .then((response) => setInvitations(response.data.invitations))
            }
        })
        alert("Response sent!")
        navigate(0);
    };

    return (
        <div className='container-invitations'>          
            <div>
                {sentOrReceived ? (
                    <h3>You have sent {invitations.length} notifications</h3>
                ) : (
                    <h3>You have received {invitations.length + upcoming.length} notifications</h3>
                )
                }
            </div>
            <div>
                <button onClick={handleFilter} style={{marginBottom: "3px"}}>{sentOrReceived ? "Received" : "Sent"}</button>
            </div>
            <div className='invitations-list'>
                {!sentOrReceived && upcoming.map((item) => {
                    let diff = dateDiffInDays(new Date(item.date), new Date());
                    if (diff === 0){
                    try {
                        Notification.requestPermission().then((perm) => {
                            if (perm === 'granted') {
                              new Notification('You have a new notification!', {
                                body: item.title + " is happening Today!",
                              });
                            } else if (perm === 'denied') {
                              alert('Notifications are blocked for this website. Please enable them in your browser settings.');
                            } else {
                              alert('Allow notifications for this website to receive messages!');
                            }     
                          });
                        } catch (error) {
                          console.error('Error parsing message:', error);
                        }}   
                    return (
                        <div className="menu-item">
                            <div className="item-description">
                                Reminder: <span style={{color: "purple", fontWeight: "bold"}}>{item.title}</span> is happening {diff === 0 && "Today!"} {diff === 1 && "Tomorrow!"} {diff > 1 && "in " + diff + " days!"} 
                            </div>
                        </div>
                    )})}
                {invitations.map((item) => {
                        return (<div className="menu-item">
                            {sentOrReceived ? (
                                <div className="item-description">
                                    You invited <span style={{color: "purple"}}>{item.receiver.username}</span> to <span style={{color: "purple", fontWeight: "bold"}}>{item.event.title}</span> - Status: <span style={{color: `${item.status === "ACCEPTED" ? "green" : `${item.status === "REJECTED" ? "red" : "blue"}`}`}}>{item.status}</span>
                                </div>
                            ) : ( 
                                <div className="item-description">
                                    {item.sender.username} invited you to {item.event.title}
                                    <div className="item-buttons">
                                        <button onClick={() => handleResponse(item.id, "ACCEPTED")}>Accept</button>
                                        <button onClick={() => handleResponse(item.id, "REJECTED")} style={{backgroundColor: "red"}}>Decline</button>
                                    </div>
                                </div>
                            )}
                        </div>)
                    })
                }
            </div>
        </div>
    )
};

export default InvitationComponent;