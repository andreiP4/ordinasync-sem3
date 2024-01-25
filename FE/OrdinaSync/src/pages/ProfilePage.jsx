import 'bootstrap/dist/css/bootstrap.min.css';
import TemplateDesign from "../components/TemplateDesign.jsx";
import { Link } from 'react-router-dom';
import ProfileComponent from '../components/ProfilePage/ProfileComponent.jsx';

const ProfilePage = () => {
    return(
        <div>
            <TemplateDesign pageContent={<ProfileComponent/>}/>
            <Link to="/admin/createevent">Create event page</Link>
        </div>
        
    );
}

export default ProfilePage;