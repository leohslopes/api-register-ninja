package com.leonardo.apiregisterninja.service;

import com.leonardo.apiregisterninja.dto.user.UpdateUserRequest;
import com.leonardo.apiregisterninja.dto.user.UserProfileResponse;
import com.leonardo.apiregisterninja.dto.user.UserRequest;
import com.leonardo.apiregisterninja.entity.User;
import com.leonardo.apiregisterninja.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public User create(UserRequest request) {

        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(
                        encoder.encode(request.password()))
                .gender(request.gender())
                .photo(request.photo())
                .createDate(LocalDateTime.now())
                .build();

        return repository.save(user);
    }

    public UserProfileResponse getProfile(
            String email) {

        User user =
                repository.findByEmail(email)
                        .orElseThrow();

        return new UserProfileResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getGender(),
                user.getPhoto()
        );
    }

    public User updateProfile(
            String email,
            UpdateUserRequest request) {

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        user.setName(request.name());
        user.setGender(request.gender());
        user.setPhoto(request.photo());

        return repository.save(user);
    }
}
