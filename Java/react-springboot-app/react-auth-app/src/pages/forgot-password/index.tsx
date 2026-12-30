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
import { Link } from "react-router-dom";
import toast from "react-hot-toast";
import { useState } from "react";
import axios from "axios";
import { sendPasswordResetEmailApiUrl } from "@/constants";

const formSchema = z.object({
  email: z.string().email({ message: "Invalid email address." }),
});

function ForgotPasswordPage() {
  const [loading, setLoading] = useState(false);
  const form = useForm<z.infer<typeof formSchema>>({
    resolver: zodResolver(formSchema),
    defaultValues: {
      email: "",
    },
  });

  async function onSubmit(values: z.infer<typeof formSchema>) {
    try {
      setLoading(true);
      const response = await axios.post(
        sendPasswordResetEmailApiUrl + `?email=${values.email}`
      );
      toast.success(response.data.message);
      form.reset();
    } catch (error: any) {
      toast.error(
        error.response.data.message || error.message || "Something went wrong"
      );
    } finally {
      setLoading(false);
    }
  }
  return (
    <div className="flex justify-center items-center h-screen">
      <div className="border border-gray-400 p-5 rounded shadow flex flex-col w-[450px]">
        <h1 className="text-xl font-bold">Forgot password</h1>
        <hr className="my-5 border border-gray-300" />

        <Form {...form}>
          <form onSubmit={form.handleSubmit(onSubmit)} className="space-y-5">
            <div>
              <h1 className="text-sm text-gray-600">
                Enter your email to reset your password
              </h1>
              <FormField
                control={form.control}
                name="email"
                render={({ field }) => (
                  <FormItem>
                    <FormLabel></FormLabel>
                    <FormControl>
                      <Input placeholder="" {...field} />
                    </FormControl>
                    <FormMessage />
                  </FormItem>
                )}
              />
            </div>

            <Button type="submit" className="w-full" disabled={loading}>
              Send Reset Link
            </Button>

            <h1 className="text-sm">
              <Link className="underline" to={"/login"}>
                Click here to Login
              </Link>
            </h1>
          </form>
        </Form>
      </div>
    </div>
  );
}

export default ForgotPasswordPage;
