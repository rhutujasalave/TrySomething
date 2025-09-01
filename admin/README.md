# Candle Admin Panel

Next.js admin panel with Firebase Auth and Firestore integration.

## Setup

1. **Environment Variables**: Create `.env.local` with Firebase config:
   ```
   NEXT_PUBLIC_FIREBASE_API_KEY=your_api_key
   NEXT_PUBLIC_FIREBASE_AUTH_DOMAIN=your_project.firebaseapp.com
   NEXT_PUBLIC_FIREBASE_PROJECT_ID=your_project_id
   NEXT_PUBLIC_FIREBASE_STORAGE_BUCKET=your_project.appspot.com
   NEXT_PUBLIC_FIREBASE_MESSAGING_SENDER_ID=123456789
   NEXT_PUBLIC_FIREBASE_APP_ID=1:123456789:web:abcdef
   ```

2. **Install Dependencies**:
   ```bash
   npm install
   npm install firebase-admin  # For admin script
   ```

3. **Deploy Firestore Rules**:
   ```bash
   firebase deploy --only firestore:rules
   ```

4. **Set Admin Claims**:
   - Download service account key from Firebase Console
   - Save as `serviceAccountKey.json`
   - Run: `node setAdminClaim.js <USER_UID>`

5. **Run Development Server**:
   ```bash
   npm run dev
   ```

## Features

- **Authentication**: Google sign-in with admin role check
- **Products**: CRUD operations with real-time updates
- **Orders**: View and advance order status
- **Security**: Protected routes with custom claims

## Security

- Only users with `admin: true` custom claim can access admin pages
- Firestore rules enforce read/write permissions
- Client-side guards prevent unauthorized access

## Deployment

```bash
npm run build
# Deploy to Vercel, Netlify, or Firebase Hosting
```
