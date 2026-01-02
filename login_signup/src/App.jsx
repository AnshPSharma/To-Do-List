import { BrowserRouter, Routes, Route } from "react-router-dom";
import Login from "./components/Login";
import Signup from "./components/Signup";
import MentorDashboard from "./components/MentorDashboard";
import PatDashboard from "./components/PatDashboard";
import ProtectedRoute from "./components/ProtectedRoute";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />

        <Route
          path="/mentor/dashboard"
          element={
            <ProtectedRoute allowedRole="MENTOR">
              <MentorDashboard />
            </ProtectedRoute>
          }
        />

        <Route
          path="/pat/dashboard"
          element={
            <ProtectedRoute allowedRole="PAT">
              <PatDashboard />
            </ProtectedRoute>
          }
        />

        <Route path="*" element={<Login />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
