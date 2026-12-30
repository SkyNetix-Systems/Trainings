export const backendUrl = import.meta.env.VITE_BACKEND_URL;

export const loginApiUrl = backendUrl + "/users/login";
export const registerApiUrl = backendUrl + "/users/register";
export const getLoggedInUserApiUrl = backendUrl + "/users/get-logged-in-user";
export const verifyEmailApiUrl = backendUrl + "/users/verify-email";
export const sendPasswordResetEmailApiUrl = backendUrl + "/users/send-password-reset-mail";
export const resetPasswordApiUrl = backendUrl + "/users/reset-password";