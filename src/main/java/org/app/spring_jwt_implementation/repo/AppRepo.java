package org.app.spring_jwt_implementation.repo;

import org.app.spring_jwt_implementation.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppRepo extends JpaRepository<AppUser, Integer> {
    boolean existsAppUserByPasswordAndUsername(String password, String username);
}
