import { ReactNode } from 'react';
import { useAuth } from '../hooks/useAuth';
import { signInWithGoogle } from '../firebase';

interface AdminGuardProps {
  children: ReactNode;
}

export default function AdminGuard({ children }: AdminGuardProps) {
  const { user, isAdmin, loading } = useAuth();

  if (loading) {
    return <div>Loading...</div>;
  }

  if (!user) {
    return (
      <div>
        <h2>Admin Login Required</h2>
        <button onClick={signInWithGoogle}>Sign in with Google</button>
      </div>
    );
  }

  if (!isAdmin) {
    return (
      <div>
        <h2>Access Denied</h2>
        <p>You are not authorized to access the admin panel.</p>
        <p>Signed in as: {user.email}</p>
      </div>
    );
  }

  return <>{children}</>;
}
