import { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { updateProfile } from '../services/api';

// Dashboard Page (login required)
const DashboardPage = () => {
  const { user, logout } = useAuth();
  const [isEditing, setIsEditing] = useState(false);
  const [fullName, setFullName] = useState('');
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  // Set initial fullName from user
  useEffect(() => {
    if (user) {
      setFullName(user.fullName);
    }
  }, [user]);

  // Handle profile update
  const handleUpdateProfile = async (e: React.FormEvent) => {
    e.preventDefault();
    setError('');
    setMessage('');
    setLoading(true);

    try {
      await updateProfile({ fullName });
      setMessage('Profile updated successfully');
      setIsEditing(false);
      
      // Refresh page to load new data
      window.location.reload();
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to update profile');
    } finally {
      setLoading(false);
    }
  };

  // Handle logout
  const handleLogout = () => {
    logout();
    window.location.href = '/login';
  };

  if (!user) {
    return <div>Loading...</div>;
  }

  return (
    <div className="min-h-screen bg-transparent p-4 sm:p-6 lg:p-8">
      {/* Header */}
      <nav className="bg-black/20 backdrop-blur-xl border border-white/10 shadow-xl rounded-3xl mb-8">
        <div className="max-w-7xl mx-auto px-6 sm:px-8">
          <div className="flex justify-between h-20 items-center">
            <div className="text-2xl font-light text-white tracking-wider">Dashboard</div>
            <button
              onClick={handleLogout}
              className="bg-red-500/80 text-white px-5 py-2.5 rounded-xl hover:bg-red-600 transition shadow-lg backdrop-blur-sm font-medium hover:scale-105 transform duration-200"
            >
              Logout
            </button>
          </div>
        </div>
      </nav>

      {/* Content */}
      <div className="max-w-4xl mx-auto">
        <div className="px-0">
          <div className="bg-black/20 backdrop-blur-xl border border-white/10 rounded-3xl shadow-2xl p-8 sm:p-10">
            <h2 className="text-3xl font-light mb-8 text-white tracking-wide border-b border-white/10 pb-4">Profile Info</h2>

            {message && (
              <div className="bg-green-500/20 border border-green-500/50 text-green-100 px-4 py-3 rounded-xl mb-6 backdrop-blur-sm">
                {message}
              </div>
            )}

            {error && (
              <div className="bg-red-500/20 border border-red-500/50 text-red-100 px-4 py-3 rounded-xl mb-6 backdrop-blur-sm">
                {error}
              </div>
            )}

            {!isEditing ? (
              // Display data
              <div className="space-y-6">
                <div>
                  <label className="block text-gray-300 text-sm font-medium mb-2 ml-1">
                    Full Name
                  </label>
                  <p className="text-white text-lg bg-white/5 p-4 rounded-xl border border-white/10">{user.fullName}</p>
                </div>

                <div>
                  <label className="block text-gray-300 text-sm font-medium mb-2 ml-1">
                    Email
                  </label>
                  <p className="text-white text-lg bg-white/5 p-4 rounded-xl border border-white/10">{user.email}</p>
                </div>

                <div>
                  <label className="block text-gray-300 text-sm font-medium mb-2 ml-1">
                    Password
                  </label>
                  <p className="text-white text-lg bg-white/5 p-4 rounded-xl border border-white/10">********</p>
                </div>

                <div className="pt-4">
                  <button
                    onClick={() => setIsEditing(true)}
                    className="bg-white text-gray-900 font-bold py-3 px-8 rounded-xl hover:bg-gray-100 transition shadow-lg backdrop-blur-sm transform hover:scale-105 duration-200"
                  >
                    Edit Profile
                  </button>
                </div>
              </div>
            ) : (
              // Edit form
              <form onSubmit={handleUpdateProfile} className="space-y-6">
                <div>
                  <label className="block text-gray-300 text-sm font-medium mb-2 ml-1">
                    Full Name
                  </label>
                  <input
                    type="text"
                    value={fullName}
                    onChange={(e) => setFullName(e.target.value)}
                    className="w-full px-4 py-3 bg-white/5 border border-white/10 rounded-xl focus:outline-none focus:ring-2 focus:ring-orange-400/50 focus:border-orange-400 text-white placeholder-gray-400 backdrop-blur-sm transition-all duration-200"
                    required
                  />
                </div>

                <div className="flex gap-4 pt-4">
                  <button
                    type="submit"
                    disabled={loading}
                    className="bg-green-500 text-white font-bold py-3 px-8 rounded-xl hover:bg-green-600 transition shadow-lg backdrop-blur-sm transform hover:scale-105 duration-200 disabled:bg-gray-500 disabled:scale-100"
                  >
                    {loading ? 'Saving...' : 'Save'}
                  </button>
                  <button
                    type="button"
                    onClick={() => setIsEditing(false)}
                    className="bg-white/10 text-white font-bold py-3 px-8 rounded-xl hover:bg-white/20 transition shadow-lg backdrop-blur-sm border border-white/10"

                  >
                    Cancel
                  </button>
                </div>
              </form>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default DashboardPage;
