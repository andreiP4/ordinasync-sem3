import React, { useEffect, useState } from 'react';
import './InvitationComponent.css';
import InvitationService from '../../services/InvitationService';

const InvitationComponent = () => {
    const token = localStorage.getItem("accessToken");

    const [invitations, setInvitations] = useState([]);
    const [sentOrReceived, setSentOrReceived] = useState(false);
    const [isDropdownOpen, setDropdownOpen] = useState(false);

    useEffect(() => {
        if (sentOrReceived) {
            InvitationService.getSentInvitations(token)
            .then((response) => setInvitations(response.data.invitations))
        }
        else {
            InvitationService.getInvitations(token)
            .then((response) => setInvitations(response.data.invitations))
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
    };

    return (
        <div>          
            <div>
                {sentOrReceived ? (
                    <h3>You have sent {invitations.length} notifications</h3>
                ) : (
                    <h3>You have received {invitations.length} notifications</h3>
                )
                }
            </div>
            <div>
                <button onClick={handleFilter}>{sentOrReceived ? "Received" : "Sent"}</button>
            </div>
            <div>
                {invitations.map((item) => {
                    return (<div className="menu-item">
                        <div className="item-description">
                            {item.sender.username} invited you to {item.event.title}
                        </div>
                        <div className="item-buttons">
                            <button onClick={() => handleResponse(item.id, "ACCEPTED")}>Accept</button>
                            <button onClick={() => handleResponse(item.id, "REJECTED")}>Decline</button>
                        </div>
                    </div>)
                })
                }
            </div>
            
            {/* {invitations.length > 0 ? 
            <div>
                <ul>{invitations
                .map((item) => {
                    return (<p>{item.senderId} invited you to {item.eventId} 
                            <button onClick={() => handleResponse(item.id, "ACCEPTED")}>Accept</button>
                            <button onClick={() => handleResponse(item.id, "REJECTED")}>Decline</button>
                            </p>
                    )
                })
                }   
                </ul>
            </div>
            : <></>} */}
        </div>
    )
};

export default InvitationComponent;