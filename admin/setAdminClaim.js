// One-off script to set admin custom claims
// Usage: node setAdminClaim.js <USER_UID>

const { initializeApp, cert } = require('firebase-admin/app');
const { getAuth } = require('firebase-admin/auth');

// Replace with path to your service account key
// Download from Firebase Console > Project Settings > Service Accounts
const serviceAccount = require('./serviceAccountKey.json');

initializeApp({
  credential: cert(serviceAccount)
});

async function setAdmin(uid, isAdmin = true) {
  try {
    await getAuth().setCustomUserClaims(uid, { admin: isAdmin });
    console.log(`✅ Set admin=${isAdmin} for user ${uid}`);
    console.log('User must sign out and sign in again to refresh token');
  } catch (error) {
    console.error('❌ Error setting custom claims:', error);
  }
}

const uid = process.argv[2];
if (!uid) {
  console.error('Usage: node setAdminClaim.js <USER_UID>');
  process.exit(1);
}

setAdmin(uid).then(() => process.exit(0));
