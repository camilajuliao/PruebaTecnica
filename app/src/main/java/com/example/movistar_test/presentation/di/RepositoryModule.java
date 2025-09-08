package com.example.movistar_test.presentation.di;

import com.example.movistar_test.data.endpoint.ApiService;
import com.example.movistar_test.data.repository.UserRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@Module
@InstallIn(SingletonComponent.class)
public class RepositoryModule {

    @Provides
    @Singleton
    public UserRepository provideUserRepository(ApiService apiService) {
        return new UserRepository(apiService);
    }
}
