export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body style={{ fontFamily: 'sans-serif', margin: 0 }}>
        <div style={{ padding: 16, borderBottom: '1px solid #eee' }}>
          <b>Candle Admin</b>
        </div>
        <div style={{ padding: 16 }}>{children}</div>
      </body>
    </html>
  );
}


