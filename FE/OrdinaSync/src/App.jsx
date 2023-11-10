import { BrowserRouter, Route, Routes } from 'react-router-dom';
import './pages/LoginPage';
import './App.css'
import LoginPage from './pages/LoginPage';

function App() {
  return(
    <div>
      <BrowserRouter>
        <Routes>
          <Route path = "/" index element={<LoginPage/>}/>
        </Routes>
      </BrowserRouter>
    </div>
  )
  }
  

export default App
