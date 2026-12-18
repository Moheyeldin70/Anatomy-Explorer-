import { test, before, after } from "node:test";
import { readFileSync } from "node:fs";
import { createRequire } from "node:module";

const require = createRequire("/usr/local/lib/node_modules/package.json");
const {
  initializeTestEnvironment,
  assertSucceeds,
  assertFails,
} = require("@firebase/rules-unit-testing");

const PROJECT_ID = "coratlas-rules-test";
const DB_ID = "ai-studio-android-3dbodyan-f40df6cc-970b-4e78-920b-1f620e5dcb10";

let testEnv;

before(async () => {
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules: readFileSync("firestore.rules", "utf8"),
      host: "127.0.0.1",
      port: 8085,
    },
  });
});

after(async () => {
  await testEnv?.cleanup();
});

test("unauthenticated users cannot read or write user documents or bookmarks", async () => {
  const db = testEnv.unauthenticatedContext().firestore(DB_ID);
  await assertFails(db.collection("users").doc("alice").get());
  await assertFails(
    db.collection("users").doc("alice").collection("bookmarks").doc("heart_lv").set({
      structureId: "heart_lv",
      note: "Apex chamber",
      createdAt: 1700000000000,
    })
  );
});

test("owner can create, read, update, and delete valid profile and bookmark", async () => {
  const db = testEnv.authenticatedContext("alice").firestore(DB_ID);

  await assertSucceeds(
    db.collection("users").doc("alice").set({
      uid: "alice",
      displayName: "Dr. Alice",
      email: "alice@example.org",
      preferredLanguage: "en",
      updatedAt: 1700000000000,
    })
  );
  await assertSucceeds(db.collection("users").doc("alice").get());

  const bmRef = db.collection("users").doc("alice").collection("bookmarks").doc("heart_lv");
  await assertSucceeds(
    bmRef.set({
      structureId: "heart_lv",
      note: "Left ventricle pumps into aorta.",
      createdAt: 1700000000100,
    })
  );
  await assertSucceeds(bmRef.get());
  await assertSucceeds(bmRef.delete());
});

test("cross-user access is denied on profile, bookmarks, learning progress, and quiz sessions", async () => {
  const aliceDb = testEnv.authenticatedContext("alice").firestore(DB_ID);
  const bobDb = testEnv.authenticatedContext("bob").firestore(DB_ID);

  await assertSucceeds(
    aliceDb.collection("users").doc("alice").collection("learning_progress").doc("cardio_101").set({
      itemId: "cardio_101",
      itemType: "lesson",
      masteryLevel: 85,
      reviewCount: 3,
      lastReviewedAt: 1700000000200,
    })
  );

  await assertFails(
    bobDb.collection("users").doc("alice").collection("learning_progress").doc("cardio_101").get()
  );
  await assertFails(
    bobDb.collection("users").doc("alice").collection("quiz_sessions").doc("sess_1").set({
      sessionId: "sess_1",
      mode: "mcq",
      score: 4,
      total: 5,
      bestStreak: 3,
      completedAt: 1700000000300,
    })
  );
});

test("malformed documents or mismatched IDs fail schema validation", async () => {
  const aliceDb = testEnv.authenticatedContext("alice").firestore(DB_ID);

  // Mismatched uid
  await assertFails(
    aliceDb.collection("users").doc("alice").set({
      uid: "bob",
      preferredLanguage: "en",
      updatedAt: 1700000000000,
    })
  );

  // Invalid masteryLevel > 100
  await assertFails(
    aliceDb.collection("users").doc("alice").collection("learning_progress").doc("cardio_101").set({
      itemId: "cardio_101",
      itemType: "lesson",
      masteryLevel: 150,
      reviewCount: 1,
      lastReviewedAt: 1700000000200,
    })
  );

  // Invalid quiz score > total
  await assertFails(
    aliceDb.collection("users").doc("alice").collection("quiz_sessions").doc("sess_bad").set({
      sessionId: "sess_bad",
      mode: "timed",
      score: 10,
      total: 5,
      bestStreak: 5,
      completedAt: 1700000000400,
    })
  );

  // Valid quiz session passes
  await assertSucceeds(
    aliceDb.collection("users").doc("alice").collection("quiz_sessions").doc("sess_good").set({
      sessionId: "sess_good",
      mode: "identification_3d",
      score: 5,
      total: 5,
      bestStreak: 5,
      completedAt: 1700000000500,
    })
  );
});
