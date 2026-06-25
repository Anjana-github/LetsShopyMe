package com.example.letsshopyme.di

import com.example.letsshopyme.data.repository.ProductRepository
import com.example.letsshopyme.data.repository.ProductRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * STEP 1: This module tells Hilt: "whenever something asks for a
 * ProductRepository, give them a ProductRepositoryImpl."
 *
 * @Binds is used (instead of @Provides) because ProductRepositoryImpl
 * already has an @Inject constructor — Hilt just needs to know which
 * concrete class satisfies the interface.
 *
 * This indirection is exactly what lets unit tests substitute a FAKE
 * repository without touching any production code.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ): ProductRepository
}
