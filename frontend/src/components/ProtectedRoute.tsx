import { Navigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

// Component for protecting pages that require login
interface ProtectedRouteProps {
  children: React.ReactNode;
}

const ProtectedRoute = ({ children }: ProtectedRouteProps) => {
  const { isAuthenticated, loading } = useAuth();

  // Wait until data loading is complete
  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center p-4">
        <div className="bg-black/20 backdrop-blur-xl border border-white/10 p-8 rounded-3xl shadow-xl">
          <div className="text-xl text-white font-light tracking-widest animate-pulse">Loading...</div>
        </div>
      </div>
    );
  }

  // If not logged in, redirect to login page
  if (!isAuthenticated) {
    return <Navigate to="/login" replace />;
  }

  // If logged in, show the desired page
  return <>{children}</>;
};

export default ProtectedRoute;
