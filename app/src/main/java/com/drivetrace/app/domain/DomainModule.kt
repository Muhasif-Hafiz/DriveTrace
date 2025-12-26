package com.drivetrace.app.domain

import com.drivetrace.app.data.repository.LocationRepositoryImpl
import com.drivetrace.app.data.permissions.PermissionManager
import com.drivetrace.app.data.repository.TrackingSessionRepositoryImpl
import com.drivetrace.app.domain.permissions.PermissionHandler
import com.drivetrace.app.domain.repository.LocationRepository
import com.drivetrace.app.domain.repository.TrackingSessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {

    @Binds
    @Singleton
    abstract fun bindPermissionHandler(permissionManager: PermissionManager): PermissionHandler

    @Binds
    @Singleton
    abstract fun bindLocationRepository(locationRepositoryImpl: LocationRepositoryImpl): LocationRepository

    @Binds
    @Singleton
    abstract fun bindTrackingSessionRepository(trackingSessionRepositoryImpl: TrackingSessionRepositoryImpl): TrackingSessionRepository
}