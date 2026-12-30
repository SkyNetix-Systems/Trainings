import { BrowserRouter, Routes, Route } from "react-router-dom";
import RegisterPage from "./pages/register";
import LoginPage from "./pages/login";
import ForgotPasswordPage from "./pages/forgot-password";
import ResetPasswordPage from "./pages/reset-password";
import VerifyEmailPage from "./pages/verify-email";
import Homepage from "./pages/home/page";
import { Toaster } from "react-hot-toast";

function App() {
  return (
    <div>
      <BrowserRouter>
        <Routes>
          {/* Private routes */}
          <Route path="/" Component={Homepage} />

          {/* public routes */}
          <Route path="/register" Component={RegisterPage} />
          <Route path="/login" Component={LoginPage} />
          <Route path="/forgot-password" Component={ForgotPasswordPage} />
          <Route path="/reset-password" Component={ResetPasswordPage} />
          <Route path="/verify-email" Component={VerifyEmailPage} />
        </Routes>
      </BrowserRouter>
      <Toaster />
    </div>
  );
}

export default App;
