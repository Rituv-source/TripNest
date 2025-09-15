package com.tripnest.auth_service.Service;

import com.tripnest.auth_service.Model.Login;
import com.tripnest.auth_service.Repository.LoginRepository;

import java.util.Objects;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class LoginSerivce {

    @Autowired
    private LoginRepository loginRepository;
    public boolean login(String emailid, String password) {
        Optional<Login> userOpt = loginRepository.findByEmailid(emailid);
        if (userOpt.isPresent()) {
            Login login = userOpt.get();
            return Objects.equals(password, login.getPassword());
        }
        return false;
    }
}
