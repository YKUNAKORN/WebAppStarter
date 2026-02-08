// Various data types used in Frontend

// User data
export interface User {
  id: number;
  email: string;
  fullName: string;
  role: string;
  isActive: boolean;
  createdAt: string;
}

// Data for Login
export interface LoginData {
  email: string;
  password: string;
}

// Data for Register
export interface RegisterData {
  email: string;
  password: string;
  fullName: string;
}

// Response after successful Login/Register
export interface AuthResponse {
  token: string;
  email: string;
  fullName: string;
  role: string;
}

// Data for updating Profile
export interface UpdateProfileData {
  fullName: string;
}

// Data for Forgot Password
export interface ForgotPasswordData {
  email: string;
}

// Data for Reset Password
export interface ResetPasswordData {
  token: string;
  newPassword: string;
}
