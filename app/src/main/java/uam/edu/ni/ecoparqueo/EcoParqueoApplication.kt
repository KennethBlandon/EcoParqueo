package uam.edu.ni.ecoparqueo

import android.app.Application
import uam.edu.ni.ecoparqueo.di.AppContainer

class EcoParqueoApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
