package com.tripnest.trip_service.Model;

import jakarta.persistence.*;

import java.sql.Date;
import java.util.*;

@Entity
@Table(name = "tripbox")
public class Tripbox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Trip_id;
    @ManyToOne
    @JoinColumn(name =  "emailid", referencedColumnName = "emailid", nullable = false)
    private Login login;
    private String Title;
    private Date Starting_Date;
    private Date Ending_Date;
    private String Location_Name;
    private Double coverLat;
    private Double coverLng;
    @OneToMany(mappedBy = "tripbox", cascade = CascadeType.ALL)
    private List<Stop> stop;
    public Tripbox() {

    }
    public Tripbox(Login login, String Title, Date Starting_Date, Date Ending_Date, String Location_Name, Double coverLat, Double coverLng,List<Stop> stop) {
        this.login = login;
        this.Title = Title;
        this.Starting_Date = Starting_Date;
        this.Ending_Date = Ending_Date;
        this.Location_Name = Location_Name;
        this.coverLat = coverLat;
        this.coverLng = coverLng;
        this.stop=stop;
    }
    public int getTrip_id() {
        return Trip_id;
    }
    public void setTrip_id(int trip_id) {
        Trip_id = trip_id;
    }
    public Login getLogin() {
        return login;
    }
    public void setLogin(Login login) {
        this.login = login;
    }
    public String getTitle() {
        return Title;
    }
    public void setTitle(String title) {
        Title = title;
    }
    public Date getStarting_Date() {
        return Starting_Date;
    }
    public void setStarting_Date(Date starting_Date) {
        Starting_Date = starting_Date;
    }
    public Date getEnding_Date() {
        return Ending_Date;
    }
    public void setEnding_Date(Date ending_Date) {
        Ending_Date = ending_Date;
    }
    public String getLocation_Name() {
        return Location_Name;
    }
    public void setLocation_Name(String location_Name) {
        Location_Name = location_Name;
    }
    public Double getcoverLat() {
        return coverLat;
    }
    public void setcoverLat(Double coverLat) {
        this.coverLat = coverLat;
    }
    public Double getcoverLng() {
        return coverLng;
    }
    public void setcoverLng(Double coverLng) {
        this.coverLng = coverLng;
    }

}
