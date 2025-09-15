package com.tripnest.auth_service.Service;

import com.tripnest.auth_service.Model.Login;
import com.tripnest.auth_service.Model.Registration;
import com.tripnest.auth_service.Repository.LoginRepository;
import com.tripnest.auth_service.Repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class RegistrationService {
    @Autowired
    private RegistrationRepository registrationRepository;
    @Autowired
    private LoginRepository loginRepository;
    public boolean registration(Registration registration) {
        Optional<Login> existingUser = loginRepository.findByEmailid(registration.getEmailid());
        if(existingUser.isPresent()) {
            return false;
        }
        if(!Objects.equals(registration.getPassword(), registration.getCanfirmpassword())) {
            return false;
        }
        Login login=new Login(registration.getEmailid(), registration.getPassword());
        loginRepository.save(login);
        registrationRepository.save(registration);
        return true;
    }
}
