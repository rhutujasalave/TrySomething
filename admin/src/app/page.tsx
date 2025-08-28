"use client";
import { useEffect, useState } from 'react';
import { auth, db, signInWithGoogle } from '../../src/firebase';
import { onAuthStateChanged, signOut } from 'firebase/auth';
import Link from 'next/link';

export default function HomePage() {
  const [user, setUser] = useState<any>(null);

  useEffect(() => {
    return onAuthStateChanged(auth, setUser);
  }, []);

  if (!user) {
    return (
      <div>
        <h2>Admin Login</h2>
        <button onClick={signInWithGoogle}>Sign in with Google</button>
      </div>
    );
  }

  return (
    <div>
      <div style={{ display: 'flex', gap: 12, alignItems: 'center' }}>
        <div>Signed in as {user.email}</div>
        <button onClick={() => signOut(auth)}>Sign out</button>
      </div>
      <div style={{ marginTop: 16, display: 'flex', gap: 12 }}>
        <Link href="/products">Products</Link>
        <Link href="/orders">Orders</Link>
      </div>
    </div>
  );
}


