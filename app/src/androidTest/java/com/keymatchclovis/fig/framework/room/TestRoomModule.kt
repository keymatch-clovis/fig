package com.keymatchclovis.fig.framework.room

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn

@Module
@TestInstallIn(components = [SingletonComponent::class], replaces = [RoomModule::class])
object TestRoomModule {
    @Provides
    fun provide(@ApplicationContext context: Context): FigDatabase {
        return Room.inMemoryDatabaseBuilder(
            context, FigDatabase::class.java,
        ).build()
    }
}
