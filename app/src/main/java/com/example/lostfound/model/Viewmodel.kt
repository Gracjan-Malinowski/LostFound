package com.example.lostfound.model.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.lostfound.model.Post
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class LostFoundViewModel : ViewModel() {

    var posts = mutableStateListOf<Post>()
        private set

    private val db = FirebaseFirestore.getInstance()

    init {
        fetchPosts()
    }


    private fun fetchPosts() {
        db.collection("posts")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, e ->
                if (e != null || snapshot == null) return@addSnapshotListener

                posts.clear()
                for (document in snapshot.documents) {
                    val post = document.toObject(Post::class.java)

                    if (post != null) {
                        posts.add(post.copy(id = document.id))
                    }
                }
            }
    }


    fun addPost(title: String, desc: String, category: String, type: String, contact: String, onSuccess: () -> Unit) {
        val newPost = Post(
            title = title,
            description = desc,
            category = category,
            type = type,
        )

        db.collection("posts")
            .add(newPost)
            .addOnSuccessListener { onSuccess() }
    }
}