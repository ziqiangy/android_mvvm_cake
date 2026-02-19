package com.example.cake.repository

import com.example.cake.model.CakesResponseItem
import com.example.cake.remote.RetrofitClient

class CakeRepository {

    suspend fun getCakes() : Result<List<CakesResponseItem>> = try{
        val cakes = RetrofitClient.api.getCakes()
        Result.success(cakes)
    }catch(e:Exception){
        Result.failure(e)
    }
}