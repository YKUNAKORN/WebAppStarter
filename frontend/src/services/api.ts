import axios from 'axios';
import { API_BASE_URL } from '../config/constants';
import { 
  LoginData, 
  RegisterData, 
  AuthResponse, 
  User, 
  UpdateProfileData,
  ForgotPasswordData,
  ResetPasswordData
} from '../types';

// Create axios instance
const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Function to add token in header
export const setAuthToken = (token: string | null) => {
  if (token) {
    api.defaults.headers.common['Authorization'] = `Bearer ${token}`;
  } else {
    delete api.defaults.headers.common['Authorization'];
  }
};

// === Authentication APIs ===

// Register
export const register = async (data: RegisterData): Promise<AuthResponse> => {
  const response = await api.post('/auth/register', data);
  return response.data;
};

// Login
export const login = async (data: LoginData): Promise<AuthResponse> => {
  const response = await api.post('/auth/login', data);
  return response.data;
};

// Forgot password
export const forgotPassword = async (data: ForgotPasswordData): Promise<{ message: string }> => {
  const response = await api.post('/auth/forgot-password', data);
  return response.data;
};

// Reset password
export const resetPassword = async (data: ResetPasswordData): Promise<{ message: string }> => {
  const response = await api.post('/auth/reset-password', data);
  return response.data;
};

// === User APIs ===

// Get Profile
export const getProfile = async (): Promise<User> => {
  const response = await api.get('/users/profile');
  return response.data;
};

// Update Profile
export const updateProfile = async (data: UpdateProfileData): Promise<User> => {
  const response = await api.put('/users/profile', data);
  return response.data;
};

export default api;
