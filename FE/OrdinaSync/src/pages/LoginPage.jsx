import React, { useState } from 'react';
import '../services/LoginService'
import TemplateDesign from "../components/TemplateDesign.jsx";
import Login from "../components/Login.jsx";

const LoginPage = () => {

  return (
      <TemplateDesign pageContent={<Login/>}/>
  );
};

export default LoginPage;