package com.example.allinone.di

import android.content.Context
import androidx.room.Room
import com.example.allinone.data.local.AppDatabase
import com.example.allinone.data.remote.ProductApiService
import com.example.allinone.utils.Constants.PRODUCTS_BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
        @Provides
        @Singleton
        fun providesRetrofitInstance(): Retrofit {
            return Retrofit
                .Builder()
                .addConverterFactory(GsonConverterFactory.create())
                .baseUrl(PRODUCTS_BASE_URL)
                .build()
        }

        @Provides
        fun providesProductApiService(retrofit: Retrofit): ProductApiService {
            return retrofit.create(ProductApiService::class.java)
        }

        @Provides
        @Singleton
        fun providesAppDatabase(@ApplicationContext context: Context): AppDatabase {
            return Room.databaseBuilder(context,
                    AppDatabase::class.java,
                    "allinone_db")
                .build()
        }

        @Provides
        @Singleton
        fun providesCartDao(appDatabase: AppDatabase) = appDatabase.getDao()
    }

