import React, { useState } from 'react';
import '../services/LoginService'
import { useNavigate } from 'react-router-dom';
import Header from '../components/Header';
import LoginService from '../services/LoginService';
import {Link} from 'react-router-dom';

const LoginPage = () => {
  const [formData, setFormData] = useState({ name: '', password: '' });
  const navigate = useNavigate();

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    LoginService.postLogin(formData)
      .then((response) => {
        if(response.status == 200){
            navigate("/MainPage")
        }
      })
      .catch((error) => {
      });
  };

  return (
    
    <div>
      <div>
        <Header></Header>
      </div>
      <h2>Login</h2>
      <form onSubmit={handleSubmit}>
        <div>
          <label htmlFor="name">Username:</label>
          <input
            type="text"
            id="name"
            name="name"
            value={formData.name}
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
  );
};

export default LoginPage;