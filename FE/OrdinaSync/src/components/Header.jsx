import React from 'react';
import { Link, Navigate, useNavigate } from 'react-router-dom';
import styles from './Header.module.css'

const Header = () => {
    const navigate = useNavigate();

    const handleLogout = () => {
        sessionStorage.removeItem('token');
        navigate("/");
      }

    return(
        <header className={styles.header}>
            <nav className="navHeader">
                <div className='header-left'>
                    <Link to = "/schedule" className='header-link'><img src='../assets/OrdinaSync.png'></img></Link>
                    <Link to = "/events" className='header-link'>events</Link>
                </div>
                <button onClick={handleLogout} className='header-right'>logout</button>
            </nav>
        </header>
    );
}

export default Header;