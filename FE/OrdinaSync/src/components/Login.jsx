import React, {useState} from 'react';
import '../services/LoginService'
import {useNavigate} from 'react-router-dom';
import Header from '../components/Header';
import LoginService from '../services/LoginService';
import {Link} from 'react-router-dom';
import styles from '/src/pages/LoginPage.module.css'
import SignUp from "../components/SignUp.jsx";
import TemplateDesign from "./TemplateDesign.jsx";

const Login = () => {
    const [formData, setFormData] = useState({username: '', password: ''});
    const navigate = useNavigate();

    const handleChange = (e) => {
        const {name, value} = e.target;
        setFormData({...formData, [name]: value});
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        LoginService.postLogin(formData)
            .then((response) => {
                if (response.status == 200) {
                    navigate("/scheduler")
                }
            })
            .catch((error) => {
            });
    };

    return (
        <div className='text-center'>
        <div>
            <h2>Login</h2>
            <form onSubmit={handleSubmit}>
                <div>
                    <label htmlFor="username" className={styles.text}>Username:</label>
                    <input
                        type="text"
                        id="username"
                        name="username"
                        value={formData.username}
                        onChange={handleChange}
                    />
                </div>
                <div>
                    <label htmlFor="password">Password:</label>
                    <input
                        type="password"
                        id="password"
                        name="password"
                        value={formData.password}
                        onChange={handleChange}
                    />
                </div>
                <button type="submit">Login</button>
                <Link to="/RegisterPage">
                    <button>Register</button>
                </Link>
            </form>
        </div>
        </div>
    );
};

export default Login;