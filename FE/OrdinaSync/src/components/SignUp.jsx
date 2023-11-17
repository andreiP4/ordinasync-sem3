import React from 'react';

const SignUp = () => {
    return (
        <div className="container d-flex align-items-center justify-content-center"
             style={{background: '#EEB261', width: '300px', height: '380px', borderRadius: '10px', marginTop: 50}}>
            <div className="row justify-content-center">
                <div className="col-md-12">
                    <div className="text-center mb-4">
                        <h2>Sign Up</h2>
                    </div>
                    {/* Name Input */}
                    <div className="mb-3">
                        <label htmlFor="name" className="form-label">Name</label>
                        <input type="text" className="form-control" id="name"/>
                    </div>
                    {/* Email Input */}
                    <div className="mb-3">
                        <label htmlFor="email" className="form-label">Email</label>
                        <input type="email" className="form-control" id="email"/>
                    </div>
                    {/* Password Input */}
                    <div className="mb-3">
                        <label htmlFor="password" className="form-label">Password</label>
                        <input type="password" className="form-control" id="password"/>
                    </div>
                    {/* Submit Button */}
                    <div className='text-center'>
                    <button type="submit" className="btn w-75 mx-auto"
                            style={{backgroundColor: '#FBB341', color: '#ffffff'}}>Sign Up
                    </button>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default SignUp;