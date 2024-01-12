import { BrowserRouter, Route, Routes } from 'react-router-dom';
import './pages/LoginPage';
import './App.css'
import LoginPage from './pages/LoginPage';
import SchedulerPage from './pages/SchedulerPage'
import RegisterPage from "./pages/RegisterPage.jsx";
import Header from "./components/Header.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';
import ProtectedRoute from './components/ProtectedRoute.jsx';

function App() {
  return (
    <div>
      <BrowserRouter>
        <Routes>
          <Route path="/" element={<LoginPage/>}/>
          <Route path="/schedule" element={<ProtectedRoute isAllowed={["USER"]}/>}>
            <Route path="/schedule:username" element={<SchedulerPage/>}/>
          </Route>
          <Route path="/admin" element={<ProtectedRoute isAllowed={["ADMIN"]}/>}>
            <Route path="/admin/register" element={<RegisterPage/>}/>
          </Route>
        </Routes>
      </BrowserRouter>
    </div>
  );
}

export default App;
