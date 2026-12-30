import { z } from "zod";
import { zodResolver } from "@hookform/resolvers/zod";
import { useForm } from "react-hook-form";
import { Button } from "@/components/ui/button";
import {
  Form,
  FormControl,
  FormField,
  FormItem,
  FormLabel,
  FormMessage,
} from "@/components/ui/form";
import { Input } from "@/components/ui/input";
import { Link, useNavigate } from "react-router-dom";
import { useState } from "react";
import toast from "react-hot-toast";
import axios from "axios";
import { resetPasswordApiUrl } from "@/constants";

const formSchema = z.object({
  password: z
    .string()
    .min(6, { message: "Password must be at least 6 characters." }),
  confirmPassword: z
    .string()
    .min(6, { message: "Password must be at least 6 characters." }),
});

function ResetPasswordPage() {
  const searchParams = new URLSearchParams(window.location.search);
  const navigate = useNavigate();
  const token = searchParams.get("token");
  const [loading, setLoading] = useState(false);
  const form = useForm<z.infer<typeof formSchema>>({
    resolver: zodResolver(formSchema),
    defaultValues: {
      password: "",
      confirmPassword: "",
    },
  });

  async function onSubmit(values: z.infer<typeof formSchema>) {
    try {
      setLoading(true);
      if (values.password !== values.confirmPassword) {
        toast.error("Passwords do not match");
        return;
      }
      const response = await axios.post(resetPasswordApiUrl, {
        password: values.password,
        token,
      });
      toast.success(response.data.message);
      form.reset();
      navigate("/login");
    } catch (error: any) {
      toast.error(
        error?.response?.data?.message ||
          error.message ||
          "Something went wrong"
      );
    } finally {
      setLoading(false);
    }
  }
  return (
    <div className="flex justify-center items-center h-screen">
      <div className="border border-gray-400 p-5 rounded shadow flex flex-col w-[450px]">
        <h1 className="text-xl font-bold">Reset password</h1>
        <hr className="my-5 border border-gray-300" />

        <Form {...form}>
          <form onSubmit={form.handleSubmit(onSubmit)} className="space-y-5">
            <FormField
              control={form.control}
              name="password"
              render={({ field }) => (
                <FormItem>
                  <FormLabel>Password</FormLabel>
                  <FormControl>
                    <Input type="password" placeholder="" {...field} />
                  </FormControl>
                  <FormMessage />
                </FormItem>
              )}
            />

            <FormField
              control={form.control}
              name="confirmPassword"
              render={({ field }) => (
                <FormItem>
                  <FormLabel>Confirm Password</FormLabel>
                  <FormControl>
                    <Input placeholder="" type="password" {...field} />
                  </FormControl>
                  <FormMessage />
                </FormItem>
              )}
            />
            <Button type="submit" className="w-full" disabled={loading}>
              Reset Password
            </Button>

            <h1 className="text-sm">
              <Link className="underline" to={"/login"}>
                Click here to login
              </Link>
            </h1>
          </form>
        </Form>
      </div>
    </div>
  );
}

export default ResetPasswordPage;
