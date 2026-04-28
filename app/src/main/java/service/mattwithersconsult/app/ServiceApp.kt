package service.mattwithersconsult.app

import android.app.Application
import service.mattwithersconsult.app.di.dataModule
import service.mattwithersconsult.app.di.dispatcherModule
import service.mattwithersconsult.app.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class TMWRSApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@TMWRSApp)
            modules(appModules)
        }
    }
}
