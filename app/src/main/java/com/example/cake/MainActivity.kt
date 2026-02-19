package com.example.cake

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cake.databinding.ActivityMainBinding
import com.example.cake.viewmodel.CakesViewModel


import androidx.compose.remote.creation.compose.state.log
import com.example.cake.ui.CakesAdapter


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: CakesViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //setup recyclerview
        setUpRecyclerView()
        setUpViewModel()
        observeData()
        viewModel.fetchCakes()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setUpRecyclerView(){
        binding.cakesRecyclerView.layoutManager = LinearLayoutManager(this@MainActivity)
    }

    private fun observeData(){
        viewModel.cakes.observe(this){ cakes ->

            Log.i("Data", cakes[0].title)
            binding.cakesRecyclerView.adapter = CakesAdapter(cakes)

        }

        viewModel.loading.observe(this){isLoading ->

        }
        viewModel.error.observe(this){errorMsg ->
            Toast.makeText(this,errorMsg, Toast.LENGTH_LONG).show()
        }
    }

    private fun setUpViewModel(){
        viewModel = ViewModelProvider(this) [CakesViewModel::class.java]
    }
}