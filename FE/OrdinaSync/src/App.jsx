import { BrowserRouter, Route, Routes } from 'react-router-dom';
import './pages/LoginPage';
import './App.css'
import LoginPage from './pages/LoginPage';
import SchedulerPage from './pages/SchedulerPage'
import RegisterPage from "./pages/RegisterPage.jsx";
import EventsPage from "./pages/EventsPage.jsx"
import Header from "./components/Header.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';

function App() {
  return (
    <div>
      <BrowserRouter>
        <Routes>
          <Route path="/" index element={<LoginPage/>}/>
          <Route path="/scheduler" element={<SchedulerPage userId={""}/>} />
          <Route path="/events" element={<EventsPage/>} />
          <Route path="/register" index element={<RegisterPage/>}/>
        </Routes>
      </BrowserRouter>
    </div>
  );
}

export default App;
