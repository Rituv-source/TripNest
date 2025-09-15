package com.tripnest.auth_service.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "registration")
public class Registration {
    @Id
    private String emailid;
    private String password;
    private String canfirmpassword;
    private String firstname;
    private String lastname;
    private int phone;

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }
    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getCanfirmpassword() {
        return canfirmpassword;
    }

    public void setCanfirmpassword(String canfirmpassword) {
        this.canfirmpassword = canfirmpassword;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }
    public Registration()
    {

    }
    public Registration(String emailid, String password, String canfirmpassword, String firstname, String lastname,int phone) {
        this.emailid = emailid;
        this.password = password;
        this.canfirmpassword = canfirmpassword;
        this.firstname = firstname;
        this.lastname = lastname;
        this.phone = phone;
    }
}
