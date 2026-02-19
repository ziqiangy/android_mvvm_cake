package com.example.cake.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cake.model.CakesResponseItem
import com.example.cake.repository.CakeRepository
import kotlinx.coroutines.launch



    class CakesViewModel : ViewModel(){
        private val repository = CakeRepository()

        private val _cakes = MutableLiveData<List<CakesResponseItem>>()

        val cakes: LiveData<List<CakesResponseItem>> = _cakes

        private val _loading = MutableLiveData<Boolean>()

        val loading: LiveData<Boolean> = _loading

        private val _error= MutableLiveData<String>()

        val error: LiveData<String> = _error

        fun fetchCakes(){
            viewModelScope.launch{
                _loading.value = true
                repository.getCakes()
                    .onSuccess {cakes ->
                        _cakes.value = cakes
                        _loading.value = false
                    }
                    .onFailure{ exception ->
                        _error.value = exception.message
                        _loading.value = false

                    }
            }
        }
    }
