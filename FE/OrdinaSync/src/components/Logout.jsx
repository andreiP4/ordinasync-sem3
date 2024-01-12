import { useNavigate } from "react-router-dom";

function Logout() {
    localStorage.clear();
    sessionStorage.clear();
    useNavigate("/");
}

export default Logout;