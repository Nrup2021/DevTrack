package com.nrup.devtrack.di

import com.nrup.devtrack.core.common.dispatcher.DefaultDispatcherProvider
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module providing application-level Singleton dependencies.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    /**
     * Binds the production [DefaultDispatcherProvider] implementation to the [DispatcherProvider] interface.
     *
     * Why `@Binds` instead of `@Provides`:
     * `@Binds` is more efficient than `@Provides` because Hilt/Dagger generates no factory instantiation code;
     * it directly casts the implementation class instance.
     */
    @Binds
    @Singleton
    abstract fun bindDispatcherProvider(
        dispatcherProvider: DefaultDispatcherProvider
    ): DispatcherProvider
}
