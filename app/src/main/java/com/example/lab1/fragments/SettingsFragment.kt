package com.example.lab1.fragments

import android.content.Context
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lab1.R
import com.example.lab1.databinding.FragmentSettingsBinding
import com.example.lab1.extensions.debugging
import androidx.core.content.edit
import androidx.lifecycle.lifecycleScope
import com.example.lab1.MainActivity
import com.example.lab1.SettingsRepo
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream


class SettingsFragment : Fragment() {
    private val directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)

    private var _binding: FragmentSettingsBinding? = null
    private val binding: FragmentSettingsBinding get() = _binding!!

    private lateinit var settingsRepo: SettingsRepo


    override fun onAttach(context: Context) {
        super.onAttach(context)
        settingsRepo = (activity as MainActivity).settingsRepo
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedPref =
            activity?.getSharedPreferences(
                getString(R.string.preference_file_key),
                Context.MODE_PRIVATE
            )
        debugging("onViewCreated")
        if (sharedPref != null) {
            binding.fileName.setText(sharedPref.getString("file_name","32"))
            binding.switch2.isChecked = sharedPref.getBoolean(getString(R.string.theme_text), false)
        }

        lifecycleScope.launch {
            binding.checkBox.isChecked = settingsRepo.getCheckbox()
        }

        val name = "${sharedPref?.getString("file_name","32")}.txt"

        val internalFile = File(context?.filesDir, getString(R.string.backup_txt_name))
        val externalFile = File(directory, name)

        binding.saveButton.setOnClickListener {
            val newName = binding.fileName.text.toString()

            if ((name != newName)
                && Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED
                && externalFile.exists()){
                FileOutputStream(internalFile).use { fos ->
                    fos.write(externalFile.readText().toByteArray())
                }
                externalFile.delete()


            }
            sharedPref?.edit {
                putBoolean(getString(R.string.theme_text), binding.switch2.isChecked)
                putString("file_name",binding.fileName.text.toString())
                apply()
            }

            lifecycleScope.launch {
                settingsRepo.setCheckbox(binding.checkBox.isChecked)
            }



            findNavController().navigate(R.id.action_settingsFragment_to_homeFragment)

        }

        if (Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED){

            if (externalFile.exists()){
                updateFile(externalFile)
                binding.deleteButton.setOnClickListener {

                    FileOutputStream(internalFile).use { fos ->
                        fos.write(externalFile.readText().toByteArray())
                    }

                    externalFile.delete()
                    binding.file.visibility = View.GONE
                    binding.restoreButton.visibility = View.VISIBLE
                }

            }

            if (internalFile.exists()){
                binding.restoreButton.visibility = View.VISIBLE

                binding.restoreButton.setOnClickListener {

                    FileOutputStream(externalFile).use { fos ->
                        fos.write(internalFile.readText().toByteArray())
                    }
                    internalFile.delete()
                    binding.restoreButton.visibility = View.GONE
                    updateFile(externalFile)

                }
            }

        }





    }
    fun updateFile( file: File){
        val inputAsString = FileInputStream(file).bufferedReader().use {
            debugging(file.readText().count().toString())
            binding.file.visibility = View.VISIBLE
            "${file.name} : ${file.readText().count()} символов".also {
                binding.realFileName.text = it
            }
        }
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