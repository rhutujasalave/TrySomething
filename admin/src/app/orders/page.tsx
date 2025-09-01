"use client";
import { useEffect, useState } from 'react';
import { collection, onSnapshot, updateDoc, doc } from 'firebase/firestore';
import { db } from '../../../src/firebase';
import AdminGuard from '../../components/AdminGuard';

type Order = { id: string; userId: string; address: string; paymentMethod: string; totalAmount: number; status: string };

export default function OrdersPage() {
  const [orders, setOrders] = useState<Order[]>([]);

  useEffect(() => {
    const unsub = onSnapshot(collection(db, 'orders'), snap => {
      setOrders(snap.docs.map(d => ({ id: d.id, ...(d.data() as any) })));
    });
    return unsub;
  }, []);

  const advance = async (o: Order) => {
    const flow = ['confirmed', 'packed', 'shipped', 'out_for_delivery', 'delivered'];
    const idx = flow.indexOf(o.status);
    const next = flow[Math.min(flow.length - 1, idx + 1)];
    await updateDoc(doc(db, 'orders', o.id), { status: next });
  };

  return (
    <AdminGuard>
      <div>
        <h2>Orders</h2>
        <table>
          <thead>
            <tr><th>ID</th><th>User</th><th>Total</th><th>Status</th><th>Action</th></tr>
          </thead>
          <tbody>
            {orders.map(o => (
              <tr key={o.id}>
                <td>{o.id.slice(0,8)}…</td>
                <td>{o.userId || 'guest'}</td>
                <td>₹{o.totalAmount}</td>
                <td>{o.status}</td>
                <td><button onClick={() => advance(o)}>Advance</button></td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </AdminGuard>
  );
}


