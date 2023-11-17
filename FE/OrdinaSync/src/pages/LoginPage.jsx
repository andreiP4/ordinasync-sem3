import React, { useState } from 'react';
import '../services/LoginService'
import { useNavigate } from 'react-router-dom';
import Header from '../components/Header';
import LoginService from '../services/LoginService';

const LoginPage = () => {
  const [formData, setFormData] = useState({ username: '', password: '' });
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
          //TODO put the name of your page below instead of "/". to set up name for your page see App.jsx
            navigate("/scheduler")
        }
      })
      .catch((error) => {
      });
  };

  return (
    
    <div>
      <h2>Login</h2>
      <form onSubmit={handleSubmit}>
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
        <button type="submit">Login</button>
      </form>
    </div>
  );
};

export default LoginPage;