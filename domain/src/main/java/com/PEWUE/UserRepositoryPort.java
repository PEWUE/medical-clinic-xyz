package com.PEWUE;

import java.util.Optional;

public interface UserRepositoryPort {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findById(Long id);

    PagePojo<User> findAll(PageRequest pageRequest);

    User save(User user);
}
