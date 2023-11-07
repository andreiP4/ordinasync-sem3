import React from 'react';
import { Link, Navigate, useNavigate } from 'react-router-dom';

const Header = () => {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate("/");
      }

    return(
        <header>
            <nav className="navHeader">
                <div className='header-left'>
                    <Link to = "/schedule" className='header-link'><img src='../assets/Ordina-logo.svg'></img></Link>
                    <Link to = "/events" className='header-link'>events</Link>
                </div>
                <button onClick={handleLogout} className='header-right'>logout</button>
            </nav>
        </header>
    );
}

export default Header;