package com.tripnest.auth_service.Controller;

import com.tripnest.auth_service.Model.Registration;
import com.tripnest.auth_service.Service.LoginSerivce;
import com.tripnest.auth_service.Service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthserviceController {
    @Autowired
    private LoginSerivce loginSerivce;
    @Autowired
    private RegistrationService registrationService;
    @PostMapping("/login")
    public boolean login(@RequestParam String emailid, @RequestParam String password) {
        return loginSerivce.login(emailid,password);
    }
    @PostMapping("/registration")
    public boolean registration(@RequestBody Registration registration)
    {
        return registrationService.registration(registration);
    }
}
