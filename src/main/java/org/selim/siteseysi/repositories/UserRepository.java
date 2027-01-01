package org.selim.siteseysi.repositories;

import org.selim.siteseysi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

}
