package com.example.movistar_test.domain;

import com.example.movistar_test.data.model.User;
import com.example.movistar_test.data.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;


public class GetUsersUseCase {

    private final UserRepository userRepository;

    @Inject
    public GetUsersUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(UseCaseCallback<List<User>> callback) {
        userRepository.getUsers(new UserRepository.ApiCallback<List<com.example.movistar_test.data.model.User>>() {
            @Override
            public void onSuccess(List<com.example.movistar_test.data.model.User> dataUsers) {
                List<User> domainUsers = new ArrayList<>();

                if (dataUsers != null) {
                    for (com.example.movistar_test.data.model.User dataUser : dataUsers) {
                        domainUsers.add(new User(
                                dataUser.getId(),
                                dataUser.getName(),
                                dataUser.getMail(),
                                dataUser.getNumero_movil()
                        ));
                    }
                }

                callback.onSuccess(domainUsers);
            }

            @Override
            public void onError(String error) {
                callback.onError(error);
            }
        });
    }

    public interface UseCaseCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}