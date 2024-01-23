import { useNavigate } from "react-router-dom";

function Logout() {
    sessionStorage.clear();
    sessionStorage.clear();
    useNavigate("/");
}

export default Logout;