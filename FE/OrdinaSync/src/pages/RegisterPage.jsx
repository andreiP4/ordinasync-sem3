import SignUp from "../components/SignUp.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';
import TemplateDesign from "../components/TemplateDesign.jsx";
import { Link } from 'react-router-dom';

const RegisterPage = () => {
    return(
        <div>
            <TemplateDesign pageContent={<SignUp/>}/>
            <Link to="/admin/createevent">Create event page</Link>
        </div>
        
    );
}

export default RegisterPage;