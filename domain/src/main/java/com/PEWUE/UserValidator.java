package com.PEWUE;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class UserValidator {

    public static void validateCreateUser(User user, UserRepositoryPort userRepositoryPort) {
        if (user.getId() == null) {
            if (user.getUsername() == null || user.getPassword() == null || user.getEmail() == null) {
                throw new FieldsShouldNotBeNullException();
            }
            if (userRepositoryPort.findByEmail(user.getEmail()).isPresent()) {
                throw new EmailAlreadyExistsException(user.getEmail());
            }
            if (userRepositoryPort.findByUsername(user.getUsername()).isPresent()) {
                throw new UsernameAlreadyExistsException(user.getUsername());
            }
        } else {
            if (userRepositoryPort.findById(user.getId()).isEmpty()) {
                throw new UserNotFoundException(user.getId());
            }
        }
    }

    public static void validateEditUser(User user, UserRepositoryPort userRepositoryPort) {
        if (user.getUsername() == null || user.getPassword() == null || user.getEmail() == null) {
            throw new FieldsShouldNotBeNullException();
        }
        if (userRepositoryPort.findByEmail(user.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException(user.getEmail());
        }
        if (userRepositoryPort.findByUsername(user.getUsername()).isPresent()) {
            throw new UsernameAlreadyExistsException(user.getUsername());
        }
    }

    public static void validatePassword(String password) {
        if (password == null) {
            throw new FieldsShouldNotBeNullException();
        }
    }
}
