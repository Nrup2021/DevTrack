package com.nrup.devtrack.di

import android.content.Context
import androidx.room.Room
import com.nrup.devtrack.core.database.DevTrackDatabase
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.core.database.dao.TaskDao
import com.nrup.devtrack.core.database.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module configuring Room Database instance and DAOs dependency injection.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * Provides the application-wide [@Singleton] [DevTrackDatabase] instance.
     */
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): DevTrackDatabase {
        return Room.databaseBuilder(
            context,
            DevTrackDatabase::class.java,
            DevTrackDatabase.DATABASE_NAME
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideUserDao(database: DevTrackDatabase): UserDao = database.userDao()

    @Provides
    fun provideProjectDao(database: DevTrackDatabase): ProjectDao = database.projectDao()

    @Provides
    fun provideTaskDao(database: DevTrackDatabase): TaskDao = database.taskDao()
}
