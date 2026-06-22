package uam.edu.ni.ecoparqueo.di

import android.content.Context
import uam.edu.ni.ecoparqueo.data.local.SessionManager
import uam.edu.ni.ecoparqueo.data.remote.EcoParqueoApi
import uam.edu.ni.ecoparqueo.data.remote.RetrofitClient
import uam.edu.ni.ecoparqueo.data.repository.AuthRepository
import uam.edu.ni.ecoparqueo.data.repository.FlujoRepository
import uam.edu.ni.ecoparqueo.data.repository.ParqueoRepository

class AppContainer(context: Context) {
    val sessionManager = SessionManager(context)
    private val api: EcoParqueoApi = RetrofitClient.retrofit.create(EcoParqueoApi::class.java)
    val authRepository = AuthRepository(api, sessionManager)
    val parqueoRepository = ParqueoRepository(api)
    val flujoRepository = FlujoRepository(api)
}

