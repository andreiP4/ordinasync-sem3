import React from "react";
import { Nav, Navbar, Button, Container } from "react-bootstrap";
import logo from "../assets/OrdinaSync3-removebg-preview.png";
import SignUp from "./SignUp.jsx";
import Footer from "./Footer.jsx";
import PropTypes from "prop-types";
import { Link } from "react-router-dom";
import Logout from "./Logout.jsx"; // Assuming you have a Logout component or function

const TemplateDesign = ({ pageContent }) => {
  const token = sessionStorage.getItem("accessToken");
  const handleLogout = Logout();

  return (
      <div
          className="d-flex flex-column min-vh-100"
          style={{ background: "linear-gradient(#F7BE6A, #BA722E)" }}
      >
        <Navbar bg="dark" variant="dark">
          <Container>
            <Navbar.Brand href="https://ordina.com">
              <img
                  src={logo}
                  width="200"
                  height="60"
                  className="d-inline-block align-top"
              />
            </Navbar.Brand>
            {token && ( // Conditionally render the "Log Out" button
                <div className="ml-auto">
                  <Button variant="light" onClick={handleLogout}>
                      Log Out
                  </Button>
                </div>
            )}
          </Container>
        </Navbar>
        <div className="content pb-5">{pageContent}</div>
        <Footer />
      </div>
  );
};

TemplateDesign.propTypes = {
  pageContent: PropTypes.node.isRequired,
};

export default TemplateDesign;