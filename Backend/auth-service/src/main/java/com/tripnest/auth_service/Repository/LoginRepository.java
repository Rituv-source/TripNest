package com.tripnest.auth_service.Repository;

import com.tripnest.auth_service.Model.Login;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginRepository extends JpaRepository<Login,String> {

    Optional<Login> findByEmailid(String emailid);
}
