package com.example.giphyapplication.di

import android.app.Application
import android.content.Context
import com.example.giphyapplication.data.remote.GiphyApi
import com.example.giphyapplication.data.repositories.GiphyRepository
import com.example.giphyapplication.data.repositories.GiphyRepositoryImpl
import com.example.giphyapplication.domain.usecases.DownloadGifUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGiphyRepository(api: GiphyApi): GiphyRepository {
        return GiphyRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun provideApplicationContext(app: Application): Context {
        return app.applicationContext
    }

    @Provides
    @Singleton
    fun provideDownloadGifUseCase(context: Context): DownloadGifUseCase {
        return DownloadGifUseCase(context)
    }
}
