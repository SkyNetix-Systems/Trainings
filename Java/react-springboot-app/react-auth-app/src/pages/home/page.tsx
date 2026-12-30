import { Button } from "@/components/ui/button";
import { getLoggedInUserApiUrl } from "@/constants";
import type { IUser } from "@/interfaces";
import axios from "axios";
import { useEffect, useState } from "react";
import toast from "react-hot-toast";
import { useNavigate } from "react-router-dom";

function Homepage() {
  const [user, setUser] = useState<IUser | null>(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  const fetchUser = async () => {
    try {
      setLoading(true);
      const token = localStorage.getItem("token");
      const response = await axios.get(getLoggedInUserApiUrl, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });
      setUser(response.data.data);
    } catch (error: any) {
      toast.error(
        error?.response?.data?.message ||
          error.message ||
          "Something went wrong"
      );
      navigate("/login");
    } finally {
      setLoading(false);
    }
  };

  const onLogout = () => {
    localStorage.removeItem("token");
    toast.success("Logged out successfully");
    navigate("/login");
  };

  useEffect(() => {
    fetchUser();
  }, []);

  if (loading) {
    return (
      <div className="flex items-center justify-center h-screen">
        Loading.....
      </div>
    );
  }

  return (
    <div className="p-5 flex items-center justify-center h-screen">
      <div className="flex flex-col gap-2 rounded border border-gray-400 p-5 w-96">
        <h1 className="text-lg font-bold">USER INFO</h1>
        <hr className="my-2 border-gray-300" />
        <h1 className="flex justify-between">
          User Id : <b>{user?.id}</b>
        </h1>
        <h1 className="flex justify-between">
          Name : <b>{user?.name}</b>
        </h1>
        <h1 className="flex justify-between">
          Email : <b>{user?.email}</b>
        </h1>
        <h1 className="flex justify-between">
          Verified : <b>{user?.verified ? "Yes" : "No"}</b>
        </h1>

        <Button className="w-full" onClick={onLogout}>
          Logout
        </Button>
      </div>
    </div>
  );
}

export default Homepage;
