import React, {useState} from 'react';
import { Link, useNavigate } from 'react-router-dom';
import RegisterService from '../services/RegisterService';
import Logout from './Logout';
import 'bootstrap/dist/css/bootstrap.min.css';

const SignUp = () => {

    const token = localStorage.getItem("accessToken");
    const [formData, setFormData] = useState({email: '', username: '', password: ''});
    const navigate = useNavigate();

    const handleChange = (e) => {
        const {name, value} = e.target;
        setFormData({...formData, [name]: value});
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        RegisterService.postRegister(formData, token)
            .then((response) => {
                if (response.status == 200) {
                    navigate("/")
                }
            })
            .catch((error) => {
            });
    };

    return (
        <div className="container d-flex align-items-center justify-content-center text-center"
             style={{background: '#EEB261', width: '300px', height: '380px', borderRadius: '10px'}}>
            <form onSubmit={handleSubmit} style={{alignItems: 'center'}}>
                <div className="row justify-content-center">
                    <div className="col-md-12">
                        <div className="text-center mb-4">
                            <h2>Sign Up</h2>
                        </div>
                            {/* Name Input */}
                            <div className="mb-3">
                                <label htmlFor="username" className="form-label">Username</label>
                                <input type="text" className="form-control" id="username" name="username" onChange={handleChange} value={formData.username}/>
                            </div>
                            {/* Email Input */}
                            <div className="mb-3">
                                <label htmlFor="email" className="form-label">Email</label>
                                <input type="email" className="form-control" id="email" name="email" onChange={handleChange} value={formData.email}/>
                            </div>
                            {/* Password Input */}
                            <div className="mb-3">
                                <label htmlFor="password" className="form-label">Password</label>
                                <input type="password" className="form-control" id="password" name="password" onChange={handleChange} value={formData.password}/>
                            </div>
                            {/* Submit Button */}
                            <div className='text-center'>
                            <button type="submit" className="btn w-75 mx-auto"
                                    style={{backgroundColor: '#FBB341', color: '#ffffff'}}>Sign Up
                            </button>
                            </div>
                    </div>
                </div>
                <button type="button" style={{backgroundColor:'#fbb341'}} className="btn"><Link onClick={Logout} style={{
                    color: '#ffffff',
                backgroundColor: 'transparent'}}>Log Out</Link></button>
            </form>
        </div>
    );
};

export default SignUp;