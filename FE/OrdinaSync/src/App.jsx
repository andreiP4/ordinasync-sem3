import { BrowserRouter, Route, Routes } from "react-router-dom";
import "./pages/LoginPage";
import "./App.css";
import LoginPage from "./pages/LoginPage";
import SchedulerPage from "./pages/SchedulerPage";

function App() {
  return (
    <div>
      <BrowserRouter>
        <Routes>
          <Route path="/" index element={<LoginPage />} />
          <Route path="/scheduler" element={<SchedulerPage userId={""} />} />
        </Routes>
      </BrowserRouter>
    </div>
  );
}

export default App;
