package com.keymatchclovis.fig.framework.room

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {
    @Provides
    fun provide(@ApplicationContext context: Context): FigDatabase {
        return Room.databaseBuilder(
            context, FigDatabase::class.java, DATABASE_NAME
        ).build()
    }
}