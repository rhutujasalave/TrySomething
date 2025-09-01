"use client";
import { useEffect, useState } from 'react';
import { db } from '../../../src/firebase';
import { addDoc, collection, deleteDoc, doc, onSnapshot } from 'firebase/firestore';
import AdminGuard from '../../components/AdminGuard';

type Product = { id?: string; name: string; price: number; imageUrl: string; fragrance?: string; size?: string; color?: string };

export default function ProductsPage() {
  const [products, setProducts] = useState<Product[]>([]);
  const [form, setForm] = useState<Product>({ name: '', price: 0, imageUrl: '' });

  useEffect(() => {
    const unsub = onSnapshot(collection(db, 'products'), snap => {
      setProducts(snap.docs.map(d => ({ id: d.id, ...(d.data() as any) })));
    });
    return unsub;
  }, []);

  const add = async () => {
    if (!form.name) return;
    await addDoc(collection(db, 'products'), form as any);
    setForm({ name: '', price: 0, imageUrl: '' });
  };

  const remove = async (id?: string) => {
    if (!id) return;
    await deleteDoc(doc(db, 'products', id));
  };

  return (
    <AdminGuard>
      <div>
        <h2>Products</h2>
        <div style={{ display: 'flex', gap: 8, marginBottom: 12 }}>
          <input placeholder="Name" value={form.name} onChange={e => setForm({ ...form, name: e.target.value })} />
          <input type="number" placeholder="Price" value={form.price} onChange={e => setForm({ ...form, price: Number(e.target.value) })} />
          <input placeholder="Image URL" value={form.imageUrl} onChange={e => setForm({ ...form, imageUrl: e.target.value })} />
          <button onClick={add}>Add</button>
        </div>
        <ul>
          {products.map(p => (
            <li key={p.id} style={{ display: 'flex', gap: 8, alignItems: 'center' }}>
              <img src={p.imageUrl} width={48} height={48} />
              <div style={{ minWidth: 160 }}>{p.name}</div>
              <div>₹{p.price}</div>
              <button onClick={() => remove(p.id)}>Delete</button>
            </li>
          ))}
        </ul>
      </div>
    </AdminGuard>
  );
}


