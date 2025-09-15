package com.tripnest.auth_service.Repository;

import com.tripnest.auth_service.Model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository  extends JpaRepository<Registration, String> {
}
