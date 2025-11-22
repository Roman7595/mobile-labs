package com.example.lab1.fragments

import android.content.Context
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab1.MainActivity
import com.example.lab1.R
import com.example.lab1.api.ApiClient
import com.example.lab1.databinding.CardBinding
import com.example.lab1.databinding.FragmentHomeBinding
import com.example.lab1.extensions.debugging
import com.example.lab1.models.Joke
import com.example.lab1.repo.JokeDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.onEmpty
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class HomeFragment : Fragment(R.layout.fragment_home) {
    lateinit var name : String
    lateinit var file : File
    private val directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)

    private lateinit var jokeDao: JokeDao

    lateinit var recyclerView : RecyclerView
    private var _binding: FragmentHomeBinding? = null
    private val binding: FragmentHomeBinding get() = _binding!!

    private var _messageAdapter: RecyclerView.Adapter<RecyclerView.ViewHolder>? = null
    private val messageAdapter: RecyclerView.Adapter<RecyclerView.ViewHolder> get() = _messageAdapter!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        debugging("onViewCreated")

        jokeDao = (activity as MainActivity).db.jokeDao()

        val sharedPref =
            activity?.getSharedPreferences(
                getString(R.string.preference_file_key),
                Context.MODE_PRIVATE
            )
        name = "${sharedPref?.getString("file_name","32")}.txt"

        file = File(directory, name)

        binding.toSettingsButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_settingsFragment)
        }

        recyclerView = binding.rvItems
        recyclerView.layoutManager =
            LinearLayoutManager(view.context)

        _messageAdapter = MessageAdapter() as RecyclerView.Adapter<RecyclerView.ViewHolder>
        recyclerView.adapter = messageAdapter


        loadJokes()

        binding.swipeToRefresh.setOnRefreshListener {
            debugging("Swiped to refreshing")
            loadJokes(true)
        }

    }


    private suspend fun reload(){
        runCatching {
            ApiClient.getJokes()
        }.onSuccess { jokes ->
            withContext(Dispatchers.IO) {
                jokeDao.deleteAll()
                jokeDao.insertAll(jokes)
                debugging(jokeDao.getAll().size.toString())
            }
            file.writeText(jokes.toString())
        }.onFailure { throwable ->
            debugging("Server error: ${throwable.message}")
        }
    }

    private fun loadJokes(refresh: Boolean = false) {
        binding.swipeToRefresh.isRefreshing = true

        lifecycleScope.launch {
            if(refresh){
                reload()
            }
            jokeDao.getAllFlow().onEmpty {
                reload()
            }

        }

        lifecycleScope.launch {
            jokeDao.getAllFlow().collect { jokes ->
                (messageAdapter as MessageAdapter).addItems(jokes)
                binding.swipeToRefresh.isRefreshing = false
            }
        }
    }

    class MessageAdapter (var jokes: MutableList<Joke> = mutableListOf<Joke>()) : RecyclerView.Adapter<MessageAdapter.ViewHolder>(){

        fun addItems(newJokes: List<Joke>) {
            var count = 0
            jokes = mutableListOf<Joke>()
            newJokes.forEach { joke ->
                if (!jokes.contains(joke)) {
                    jokes.add(index = 0, element = joke)
                    count++
                }
            }
            if (count > 0) notifyDataSetChanged()
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = CardBinding.inflate(LayoutInflater.from(parent.context), parent, false)

            return ViewHolder(view)
        }

        class ViewHolder(binding: CardBinding) : RecyclerView.ViewHolder(binding.root) {

            val joke : TextView = binding.starting
            val punchine : TextView = binding.punchine
            val type : TextView = binding.tagType

        }



        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.joke.text = jokes.get(position).setup
            holder.punchine.text = jokes.get(position).punchline
            holder.type.text = jokes.get(position).type


        }

        override fun getItemCount(): Int = jokes.size
    }


    override fun onStart() {
        super.onStart()
        debugging("onStart")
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        debugging("onDestroyView")
    }

}