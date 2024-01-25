import { BrowserRouter, Route, Routes } from 'react-router-dom';
import './pages/LoginPage';
import './App.css'
import LoginPage from './pages/LoginPage';
import SchedulerPage from './pages/SchedulerPage'
import RegisterPage from "./pages/RegisterPage.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';
import ProtectedRoute from './components/ProtectedRoute.jsx';
import EventCreatePage from './pages/EventCreatePage';
import ProfilePage from './pages/ProfilePage';

function App() {
  return (
    <div>
      <BrowserRouter>
        <Routes>
          <Route path="/" element={<LoginPage/>}/>
          <Route path="/schedule" element={<ProtectedRoute isAllowed={["USER"]}/>}>
            <Route path="/schedule/:username" element={<SchedulerPage/>}/>
            <Route path="/schedule/details" element={<ProfilePage/>}/>
          </Route>
          <Route path="/admin" element={<ProtectedRoute isAllowed={["ADMIN"]}/>}>
            <Route path="/admin/register" element={<RegisterPage/>}/>
            <Route path = "/admin/createevent" element ={<EventCreatePage/>}/>
          </Route>
        </Routes>
      </BrowserRouter>
    </div>
  );
}

export default App;
