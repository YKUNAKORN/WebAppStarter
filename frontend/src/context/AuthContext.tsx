import { createContext, useContext, useState, useEffect, ReactNode } from 'react';
import { AuthResponse, LoginData, RegisterData, User } from '../types';
import { login as loginApi, register as registerApi, getProfile, setAuthToken } from '../services/api';

// Auth Context data type
interface AuthContextType {
  user: User | null;
  token: string | null;
  loading: boolean;
  login: (data: LoginData) => Promise<void>;
  register: (data: RegisterData) => Promise<void>;
  logout: () => void;
  isAuthenticated: boolean;
}

// Create Context
const AuthContext = createContext<AuthContextType | undefined>(undefined);

// Provider Component
export const AuthProvider = ({ children }: { children: ReactNode }) => {
  const [user, setUser] = useState<User | null>(null);
  const [token, setToken] = useState<string | null>(null);
  const [loading, setLoading] = useState(true);

  // Load data from localStorage on initialization
  useEffect(() => {
    loadUserFromStorage();
  }, []);

  // Load user and token from localStorage
  const loadUserFromStorage = async () => {
    try {
      const savedToken = localStorage.getItem('token');
      
      if (savedToken) {
        setAuthToken(savedToken);
        setToken(savedToken);
        
        // Fetch user data from API
        const userData = await getProfile();
        setUser(userData);
      }
    } catch (error) {
      // If token expired, clear data
      console.error('Error loading user:', error);
      localStorage.removeItem('token');
      setAuthToken(null);
    } finally {
      setLoading(false);
    }
  };

  // Function for login
  const login = async (data: LoginData) => {
    const response: AuthResponse = await loginApi(data);
    
    // Save token
    localStorage.setItem('token', response.token);
    setToken(response.token);
    setAuthToken(response.token);
    
    // Fetch user data
    const userData = await getProfile();
    setUser(userData);
  };

  // Function for register
  const register = async (data: RegisterData) => {
    const response: AuthResponse = await registerApi(data);
    
    // Save token
    localStorage.setItem('token', response.token);
    setToken(response.token);
    setAuthToken(response.token);
    
    // Fetch user data
    const userData = await getProfile();
    setUser(userData);
  };

  // Function for logout
  const logout = () => {
    localStorage.removeItem('token');
    setToken(null);
    setUser(null);
    setAuthToken(null);
  };

  const value = {
    user,
    token,
    loading,
    login,
    register,
    logout,
    isAuthenticated: !!token,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

// Custom Hook for using AuthContext
export const useAuth = () => {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error('useAuth must be used within AuthProvider');
  }
  return context;
};
