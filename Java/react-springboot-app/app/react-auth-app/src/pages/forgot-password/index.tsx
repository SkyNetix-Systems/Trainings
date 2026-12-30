import { useForm, Controller } from "react-hook-form";
import { Link } from "react-router-dom";

// shadcn UI components
import {
  Field,
  FieldLabel,
  FieldError,
  FieldGroup,
} from "../../components/ui/field";

import {
  Card,
  CardHeader,
  CardTitle,
  CardContent,
} from "../../components/ui/card";

import { Input } from "../../components/ui/input";
import { Button } from "../../components/ui/button";

// Define form data structure
interface LoginValues {
  email: string;
}

const ForgotPassword = () => {
  // Initialize React Hook Form
  const form = useForm<LoginValues>({
    defaultValues: {
      email: "",
    },
  });

  // Handle form submission
  const onSubmit = (values: LoginValues) => {
    console.log("Verification Details:", values);
  };

  return (
    <div className="flex justify-center items-center min-h-screen">
      <Card className="w-full max-w-[450px] shadow-lg">
        <CardHeader>
          <CardTitle className="text-xl font-bold">Forgot Password</CardTitle>
        </CardHeader>

        <CardContent>
          {/* Standard HTML form */}
          <form
            onSubmit={form.handleSubmit(onSubmit)}
            className="flex flex-col gap-4"
          >
            <FieldGroup>
              {/* Email Field */}
              <Controller
                control={form.control}
                name="email"
                rules={{
                  required: "Email is required",
                  pattern: {
                    value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/,
                    message: "Enter a valid email address",
                  },
                }}
                render={({ field, fieldState }) => (
                  <Field data-invalid={fieldState.invalid}>
                    <FieldLabel htmlFor="email">Email</FieldLabel>

                    <Input
                      {...field}
                      id="email"
                      type="email"
                      placeholder="Enter your email"
                      aria-invalid={fieldState.invalid}
                    />

                    {fieldState.invalid && (
                      <FieldError errors={[fieldState.error]} />
                    )}
                  </Field>
                )}
              />
            </FieldGroup>

            {/* Submit Button */}
            <Button type="submit" className="w-full">
              Send reset link
            </Button>
            <p className="text-sm">
              Click here to{" "}
              <Link to="/login" className="text-blue-500">
                Login
              </Link>
            </p>
          </form>
        </CardContent>
      </Card>
    </div>
  );
};

export default ForgotPassword;
