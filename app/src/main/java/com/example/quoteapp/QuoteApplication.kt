package com.example.quoteapp

import android.app.Application
import com.example.quoteapp.module.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class QuoteApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@QuoteApplication)
            modules(appModule)
        }
    }
}
