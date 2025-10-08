package com.example.lab1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab1.extensions.debugging

class HomeActivity : AppCompatActivity() {
    lateinit var placeholder: TextView
    lateinit var recyclerView : RecyclerView
    lateinit var messageAdapter : MessageAdapter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        debugging("onCreate")

        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        recyclerView = findViewById(R.id.rv_items)
        recyclerView.layoutManager =
            LinearLayoutManager(this)

        messageAdapter = MessageAdapter(getMockMessages())
        recyclerView.adapter = messageAdapter
        recyclerView.scrollToPosition(0)
//        recyclerView.scrollToPosition(messageAdapter.getItemCount() - 1)

//        placeholder = findViewById<TextView>(R.id.rv_placeholder)
//        if (messageAdapter.itemCount > 0){
//            placeholder.visibility = View.GONE
//        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    private fun getMockMessages (): MutableList<Joke> {


        val messages : MutableList<Joke> = mutableListOf()

        val joke = getString(R.string.jke)
        val punchine = getString(R.string.punchine)
        val type = getString(R.string.type)

        for (i in 1..5) {
            messages.add(Joke(joke,punchine, type))
        }

        messages.addAll(messages)
        messages.addAll(messages)
        return messages
    }
    class MessageAdapter (var messages: List<Joke> = listOf()) : RecyclerView.Adapter<MessageAdapter.ViewHolder>(){


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            // Specify layout for items
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.card, parent, false)
            return ViewHolder(view)
        }

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            // Find views on layout

            val joke : TextView = view.findViewById(R.id.starting)
            val punchine : TextView = view.findViewById(R.id.punchine)
            val type : TextView = view.findViewById(R.id.tag_type)

        }



        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            // Show data from position item on layout views
            holder.joke.text = messages.get(position).joke
            holder.punchine.text = messages.get(position).punchine
            holder.type.text = messages.get(position).type


        }

        override fun getItemCount(): Int = messages.size
    }

    class Joke(){
        lateinit var type : String

        lateinit var joke : String
        lateinit var punchine : String

        constructor(joke: String, punchine: String, type : String) : this() {
            this.type = type
            this.joke = joke
            this.punchine = punchine
        }
    }


    override fun onStart() {
        super.onStart()
        debugging("onStart")
    }

    override fun onRestart() {
        super.onRestart()
        debugging("onRestart")
    }

    override fun onResume() {
        super.onResume()
        debugging("onResume")
    }

    override fun onPause() {
        super.onPause()
        debugging("onPause")
    }

    override fun onStop() {
        super.onStop()
        debugging("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        debugging("onDestroy")
    }
}