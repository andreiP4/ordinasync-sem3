import SignUp from "../components/SignUp.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';
import TemplateDesign from "../components/TemplateDesign.jsx";


const RegisterPage = () => {
    return(
        <TemplateDesign pageContent={<SignUp/>}/>
    );
}

export default RegisterPage;