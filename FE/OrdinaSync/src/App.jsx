import { BrowserRouter, Route, Routes } from 'react-router-dom';
import './pages/LoginPage';
import './App.css'
import LoginPage from './pages/LoginPage';
import RegisterPage from "./pages/RegisterPage.jsx";

function App() {
  return(
    <div>
      <BrowserRouter>
        <Routes>
          <Route path = "/" index element={<LoginPage/>}/>
            <Route path="/RegisterPage" index element={<RegisterPage/>}/>
        </Routes>
      </BrowserRouter>
    </div>
  )
  }
  

export default App
