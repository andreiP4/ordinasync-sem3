import React, {useState} from 'react';
import '../services/LoginService'
import {useNavigate} from 'react-router-dom';
import Header from '../components/Header';
import LoginService from '../services/LoginService';
import {Link} from 'react-router-dom';
import SignUp from "../components/SignUp.jsx";
import TemplateDesign from "./TemplateDesign.jsx";
import {decodeToken} from "react-jwt";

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
                    let token = localStorage.getItem("accessToken");
                    let role = decodeToken(token).roles[0];
                    console.log(role);
                    if (role == "ADMIN") {
                        navigate("/admin/register");
                    }
                    else {
                        navigate("/schedule/" + formData.username);
                    }
                }
            })
            .catch((error) => {
            });
    };

    return (
        <div className='text-center'>
        <div>
            <h2>Login</h2>
            <form onSubmit={handleSubmit} style={{alignItems: 'center'}}>
                <div>
                    <label htmlFor="username">Username:</label>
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
                <div>
                    <button type="submit">Login</button>
                </div>
            </form>
        </div>
        </div>
    );
};

export default Login;