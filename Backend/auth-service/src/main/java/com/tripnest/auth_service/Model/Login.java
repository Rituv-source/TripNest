package com.tripnest.auth_service.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "login")
public class Login {
    @Id
    @Column(name = "emailid",nullable = false)
    private String emailid;
    @Column(name = "password",nullable = false)
    private String password;
    public String getEmailid() {
        return emailid;
    }
    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Login()
    {

    }
    public Login(String emailid, String password) {
        this.emailid = emailid;
        this.password = password;
    }
}
