package com.example.icetask1opsc
/*
St10447955 & ST10461896 icetask1opsc
 */
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

/**
 * FRAGMENT: A modular part of the UI that handles its own Lifecycle.
 * This fragment connects to a Web Service using Retrofit to fetch JSON data.
 */
class PostFragment : Fragment() {

    private lateinit var titleTxt: TextView
    private lateinit var contentTxt: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_post, container, false)
        titleTxt = view.findViewById(R.id.postTitle)
        contentTxt = view.findViewById(R.id.postContent)

        fetchPost()

        return view
    }

    private fun fetchPost() {
        lifecycleScope.launch {
            try {
                val post = RetrofitInstance.api.getPost()
                titleTxt.text = post.title
                contentTxt.text = post.content
            } catch (e: Exception) {
                Toast.makeText(context, "Error fetching data: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}