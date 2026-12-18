package com.example.data.cloud

import android.content.Context
import android.util.Log
import com.example.R
import com.example.data.local.BookmarkEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.QuizStatEntity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import org.json.JSONObject

private const val FS_TAG = "CorAtlasFirestore"

enum class OperationType(val value: String) {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    LIST("list"),
    GET("get"),
    WRITE("write")
}

class FirestorePermissionException(
    val payloadJson: String,
    cause: Throwable
) : Exception("Firestore permission or validation failure", cause)

class FirestoreRepository(private val context: Context) {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val db: FirebaseFirestore by lazy {
        val dbId = context.getString(R.string.firestore_database_id)
        FirebaseFirestore.getInstance(dbId)
    }

    private fun handleFirestoreError(error: Throwable, operation: OperationType, path: String): Nothing {
        val user = auth.currentUser
        val json = JSONObject().apply {
            put("error", error.message ?: error.toString())
            put("operationType", operation.value)
            put("path", path)
            put("authInfo", JSONObject().apply {
                put("userId", user?.uid ?: JSONObject.NULL)
                put("email", user?.email ?: JSONObject.NULL)
                put("emailVerified", user?.isEmailVerified ?: false)
            })
        }.toString()
        Log.e(FS_TAG, "Firestore Error: $json", error)
        throw FirestorePermissionException(json, error)
    }

    suspend fun syncUserProfile(uid: String, displayName: String?, email: String?, preferredLanguage: String) {
        val user = auth.currentUser ?: return
        if (user.uid != uid) return
        val path = "users/$uid"
        val doc = hashMapOf<String, Any>(
            "uid" to uid,
            "preferredLanguage" to preferredLanguage,
            "updatedAt" to System.currentTimeMillis()
        )
        if (!displayName.isNullOrBlank()) doc["displayName"] = displayName.take(120)
        if (!email.isNullOrBlank()) doc["email"] = email.take(160)
        try {
            db.collection("users").document(uid).set(doc).await()
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
        }
    }

    fun observeCloudBookmarks(uid: String): Flow<List<BookmarkEntity>> = callbackFlow {
        val user = auth.currentUser
        if (user == null || user.uid != uid) {
            close()
            return@callbackFlow
        }
        val path = "users/$uid/bookmarks"
        val reg = db.collection("users").document(uid).collection("bookmarks")
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e(FS_TAG, "Bookmarks listener error on $path: ${err.message}")
                    close(err)
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { d ->
                    val sid = d.getString("structureId") ?: return@mapNotNull null
                    BookmarkEntity(
                        structureId = sid,
                        note = d.getString("note") ?: "",
                        createdAt = d.getLong("createdAt") ?: 0L
                    )
                } ?: emptyList()
                trySend(list)
            }
        awaitClose { reg.remove() }
    }

    suspend fun upsertBookmark(uid: String, bookmark: BookmarkEntity) {
        val user = auth.currentUser ?: return
        if (user.uid != uid) return
        val path = "users/$uid/bookmarks/${bookmark.structureId}"
        val payload = hashMapOf<String, Any>(
            "structureId" to bookmark.structureId,
            "note" to bookmark.note.take(1000),
            "createdAt" to bookmark.createdAt.coerceAtLeast(1L)
        )
        try {
            db.collection("users").document(uid)
                .collection("bookmarks").document(bookmark.structureId)
                .set(payload)
                .await()
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
        }
    }

    suspend fun deleteBookmark(uid: String, structureId: String) {
        val user = auth.currentUser ?: return
        if (user.uid != uid) return
        val path = "users/$uid/bookmarks/$structureId"
        try {
            db.collection("users").document(uid)
                .collection("bookmarks").document(structureId)
                .delete()
                .await()
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
        }
    }

    suspend fun upsertLearningProgress(uid: String, progress: LearningProgressEntity) {
        val user = auth.currentUser ?: return
        if (user.uid != uid) return
        val path = "users/$uid/learning_progress/${progress.itemId}"
        val payload = hashMapOf<String, Any>(
            "itemId" to progress.itemId,
            "itemType" to progress.itemType,
            "masteryLevel" to progress.masteryLevel.coerceIn(0, 100),
            "reviewCount" to progress.reviewCount.coerceIn(0, 100000),
            "lastReviewedAt" to progress.lastReviewedAt.coerceAtLeast(1L)
        )
        try {
            db.collection("users").document(uid)
                .collection("learning_progress").document(progress.itemId)
                .set(payload)
                .await()
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
        }
    }

    suspend fun saveQuizSession(uid: String, stat: QuizStatEntity) {
        val user = auth.currentUser ?: return
        if (user.uid != uid) return
        val path = "users/$uid/quiz_sessions/${stat.sessionId}"
        val safeTotal = stat.total.coerceAtLeast(1)
        val safeScore = stat.score.coerceIn(0, safeTotal)
        val safeStreak = stat.bestStreak.coerceIn(0, safeTotal)
        val payload = hashMapOf<String, Any>(
            "sessionId" to stat.sessionId,
            "mode" to stat.mode,
            "score" to safeScore,
            "total" to safeTotal,
            "bestStreak" to safeStreak,
            "completedAt" to stat.completedAt.coerceAtLeast(1L)
        )
        try {
            db.collection("users").document(uid)
                .collection("quiz_sessions").document(stat.sessionId)
                .set(payload)
                .await()
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
        }
    }
}
