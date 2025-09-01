"use client";
import { signOut } from 'firebase/auth';
import Link from 'next/link';
import AdminGuard from '../components/AdminGuard';
import { useAuth } from '../hooks/useAuth';
import { auth } from '../../src/firebase';

export default function HomePage() {
  const { user } = useAuth();

  return (
    <AdminGuard>
      <div>
        <div style={{ display: 'flex', gap: 12, alignItems: 'center' }}>
          <div>Signed in as {user?.email}</div>
          <button onClick={() => signOut(auth)}>Sign out</button>
        </div>
        <div style={{ marginTop: 16, display: 'flex', gap: 12 }}>
          <Link href="/products">Products</Link>
          <Link href="/orders">Orders</Link>
        </div>
      </div>
    </AdminGuard>
  );
}


