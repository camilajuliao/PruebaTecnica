package com.example.movistar_test.presentation.viewModels;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.movistar_test.data.model.User;
import com.example.movistar_test.domain.GetUsersUseCase;
import java.util.List;
import javax.inject.Inject;

@HiltViewModel
public class UserViewModel extends ViewModel {

    private final GetUsersUseCase getUsersUseCase;

    private final MutableLiveData<List<User>> _users = new MutableLiveData<>();
    public LiveData<List<User>> users = _users;

    private final MutableLiveData<String> _error = new MutableLiveData<>();
    public LiveData<String> error = _error;

    private final MutableLiveData<Boolean> _loading = new MutableLiveData<>();
    public LiveData<Boolean> loading = _loading;

    @Inject
    public UserViewModel(GetUsersUseCase getUsersUseCase) {
        this.getUsersUseCase = getUsersUseCase;
    }

    public void loadUsers() {
        _loading.setValue(true);
        getUsersUseCase.execute(new GetUsersUseCase.UseCaseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> result) {
                _loading.postValue(false);
                _users.postValue(result);
            }

            @Override
            public void onError(String errorMessage) {
                _loading.postValue(false);
                _error.postValue(errorMessage);
            }
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
    }
}