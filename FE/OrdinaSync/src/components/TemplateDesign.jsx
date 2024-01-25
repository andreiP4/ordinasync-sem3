import React from "react";
import { Nav, Navbar, Button, Container } from "react-bootstrap";
import logo from "../assets/OrdinaSync3-removebg-preview.png";
import Footer from "./Footer.jsx";
import PropTypes from "prop-types";
import Logout from "./Logout.jsx";
import { decodeToken } from "react-jwt";
import { useNavigate } from "react-router-dom";

const TemplateDesign = ({ pageContent }) => {
  const token = sessionStorage.getItem("accessToken");
  const handleLogout = Logout();
  const navigate = useNavigate();

  return (
    <div>
      <Navbar bg="dark" variant="dark" className="justify-content-between p-md">
        <a
          className="navbar-brand"
          href="https://ordina.com"
          style={{
            hover: "linear-gradient(#F7BE6A, #BA722E)",
            transition: "0.3s ease-in-out",
          }}
        >
          <img
            src={logo}
            width="200"
            height="60"
            className="d-inline-block align-top"
            style={{
              filter: "brightness(100%)", // Initial brightness
              transition: "filter 0.3s ease-in-out", // Smooth transition on hover
            }}
            onMouseOver={(e) => (e.target.style.filter = "brightness(85%)")} // Adjust the brightness on hover
            onMouseOut={(e) => (e.target.style.filter = "brightness(100%)")} // Restore the brightness on mouse out
          />
        </a>
        <div className="d-flex">
          {token && decodeToken(token).roles[0] === "ADMIN" && (
            <div>
              <Button
                className="btn btn-dark"
                variant="dark"
                onClick={() => navigate("/admin/register")}
              >
                Register a new User
              </Button>
              <Button
                className="btn btn-dark"
                variant="dark"
                onClick={() => navigate("/admin/createevent")}
              >
                Create Event
              </Button>
            </div>
          )}
          {token && decodeToken(token).roles[0] === "USER" && (
            <div>
              <Button
                className="btn btn-dark"
                variant="dark"
                onClick={() => navigate(`/schedule/${decodeToken(token).sub}`)}
              >
                Schedule
              </Button>
              <Button
                className="btn btn-dark"
                variant="dark"
                onClick={() => navigate("/schedule/details")}
              >
                My Profile
              </Button>
            </div>
          )}
          {token && ( // Conditionally render the "Log Out" button
            <div>
              <Button
                className="btn btn-warning"
                onClick={handleLogout}
                style={{
                  marginRight: "10px",
                  marginLeft: "20px",
                  backgroundColor: "#FBB341",
                  color: "#ffffff",
                }}
              >
                Log Out
              </Button>
            </div>
          )}
        </div>
      </Navbar>
      <div
        className="d-flex flex-column min-vh-100"
        style={{ background: "linear-gradient(#F7BE6A, #BA722E)" }}
      >
        <div className="content">{pageContent}</div>
      </div>
      <Footer />
    </div>
  );
};

TemplateDesign.propTypes = {
  pageContent: PropTypes.node.isRequired,
};

export default TemplateDesign;
