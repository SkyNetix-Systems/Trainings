import { verifyEmailApiUrl } from "@/constants";
import axios from "axios";
import { useEffect, useState } from "react";

function VerifyEmailPage() {
  const searchParams = new URLSearchParams(window.location.search);
  const token = searchParams.get("token");
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState("");
  const [success, setSuccess] = useState(false);

  const verifyEmail = async () => {
    try {
      setLoading(true);
      const response = await axios.post(verifyEmailApiUrl + `?token=${token}`);
      setSuccess(true);
      setMessage(response.data.message);
    } catch (error: any) {
      setSuccess(false);
      setMessage("Verification failed. Please try again." + error.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    verifyEmail();
  }, []);

  return (
    <div className="flex flex-col items-center justify-center h-screen">
      {loading && <p className="text-blue-500">Verifying your email...</p>}
      {!loading && message && (
        <p className={success ? "text-green-800" : "text-red-800"}>{message}</p>
      )}
    </div>
  );
}

export default VerifyEmailPage;
