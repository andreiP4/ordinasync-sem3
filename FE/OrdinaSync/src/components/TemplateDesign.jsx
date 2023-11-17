import React from 'react';
import {Nav, Navbar} from "react-bootstrap";
import logo from "../assets/OrdinaSync3-removebg-preview.png";
import SignUp from "./SignUp.jsx";
import Footer from "./Footer.jsx";
import PropTypes from "prop-types";

const TemplateDesign = ({pageContent}) => {
    return(
        <div className="d-flex flex-column min-vh-100" style={{background: 'linear-gradient(#F7BE6A, #BA722E)'}}>
            <Navbar bg="dark" variant="dark">
                <Navbar.Brand href="#home"><img src={logo} width="200" height="60"
                                                className="d-inline-block align-top"/></Navbar.Brand>
                <Nav className="ms-auto">
                    <Nav.Link href="/">Login</Nav.Link>
                    <Nav.Link href="/RegisterPage">Sign Up</Nav.Link>
                </Nav>
            </Navbar>
            <div className="content">
                {pageContent}
            </div>
            <Footer/>
        </div>
    );

}

TemplateDesign.propTypes = {
    pageContent: PropTypes.node.isRequired,
};

export default TemplateDesign;