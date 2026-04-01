package com.rlebranchu.demosupabaseandroid

import android.app.Application
import com.rlebranchu.demosupabaseandroid.core.di.coreModule
import com.rlebranchu.demosupabaseandroid.feature.authentication.di.authenticationModule
import com.rlebranchu.demosupabaseandroid.feature.profile.di.profileModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class DemoApp : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@DemoApp)
            modules(
                coreModule,
                authenticationModule,
                profileModule,
            )
        }
    }
}
