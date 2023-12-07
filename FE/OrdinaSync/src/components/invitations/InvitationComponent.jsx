import React, { useEffect, useState } from 'react';
import './InvitationComponent.css';
import InvitationService from '../../services/InvitationService';

const InvitationComponent = () => {
    const token = localStorage.getItem("accessToken");
    
    const [invitations, setInvitations] = useState([]);
    const [sentOrReceived, setSentOrReceived] = useState(false);

    useEffect(() => {
        if (sentOrReceived) {
            InvitationService.getSentInvitations(token)
            .then((response) => setInvitations(response.data))
        }
        else {
            InvitationService.getInvitations(token)
        .then((response) => setInvitations(response.data))
        }
    },[sentOrReceived])

    const handleFilter = () => {
        setSentOrReceived(!sentOrReceived)
    }

    const handleResponse = (id, status) => {
        let data = JSON.parse(`{"id": ${id}, "status": ${status}}`)
        InvitationService.updateInvitation(token, data)
        .then(() => {
            if (sentOrReceived) {
                InvitationService.getSentInvitations(token)
                .then((response) => setInvitations(response.data))
            }
            else {
                InvitationService.getInvitations(token)
            .then((response) => setInvitations(response.data))
            }
        })
    }

    return (
        <div>
          <h3>Notifications<br/><span>{invitations.length} unread</span></h3>
            <div>
                <button onClick={handleFilter}>{sentOrReceived ? "Received" : "Sent"}</button>
            </div>
            {invitations.length > 0 ? 
            <div className="dataResult">
            {invitations
            .map((item) => {
                return (<p>{item.sender.id} invited you to {item.event.id} 
                        <button onClick={handleResponse(item.id, "ACCEPTED")}>Accept</button>
                        <button onClick={handleResponse(item.id, "REJECTED")}>Decline</button>
                        </p>
                )
            })
            }
            </div>
            : <></>}

        </div>
    )
};

export default InvitationComponent;