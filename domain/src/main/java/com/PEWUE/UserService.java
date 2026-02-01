package com.PEWUE;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserService {
    private final UserRepositoryPort userRepositoryPort;

    public PagePojo<User> find(PageRequest pageRequest) {
        return userRepositoryPort.findAll(pageRequest);
    }

    public User add(User user) {
        UserValidator.validateCreateUser(user, userRepositoryPort);
        return userRepositoryPort.save(user);
    }

    public User changePassword(Long id, String password) {
        UserValidator.validatePassword(password);
        User user = userRepositoryPort.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        user.setPassword(password);
        return userRepositoryPort.save(user);
    }
}
