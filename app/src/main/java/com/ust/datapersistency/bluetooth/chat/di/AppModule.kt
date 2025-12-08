package com.ust.datapersistency.bluetooth.chat.di

import android.content.Context
import com.ust.datapersistency.bluetooth.chat.data.BluetoothDeviceControllerImpl
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDeviceController
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideBluetoothControlller(@ApplicationContext context: Context) : BluetoothDeviceController {
        return BluetoothDeviceControllerImpl(context)
    }
}