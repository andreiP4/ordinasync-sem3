import React from 'react';
import { Link, Navigate, useNavigate } from 'react-router-dom';

const Header = () => {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate("/");
      }

    return(
        <header style={headerStyle}>
            <nav style={navStyle}>
                <Link to = "/schedule" style={linkStyle}><img src='../assets/Ordina-logo.svg'></img></Link>
                <Link to = "/events" style={linkStyle}>events</Link>
                <button onClick={handleLogout} style={logoutButtonStyle}>logout</button>
            </nav>
        </header>
    );
}

export default Header;