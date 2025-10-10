package com.tripnest.trip_service.Model;


import jakarta.persistence.*;

@Entity
@Table(name = "Stop")
public class Stop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Stop_id;
    @ManyToOne
    @JoinColumn(name = "trip_id",nullable = false)
    private Tripbox tripbox;
    private String type;
    private String name;
    private String address;
    private Double lat;
    private Double lng;
    private int dayIndex;
    private int orderIndex;
    private String contactName;
    private String contactPhone;
    private String bookingRef;
    private String notes;
    private String attachmentUrl;

    public Stop(int stop_id, Tripbox tripbox, String type, String name, String address, Double lat, Double lng, int dayIndex, int orderIndex, String contactName, String contactPhone, String bookingRef, String notes, String attachmentUrl) {
        Stop_id = stop_id;
        this.tripbox = tripbox;
        this.type = type;
        this.name = name;
        this.address = address;
        this.lat = lat;
        this.lng = lng;
        this.dayIndex = dayIndex;
        this.orderIndex = orderIndex;
        this.contactName = contactName;
        this.contactPhone = contactPhone;
        this.bookingRef = bookingRef;
        this.notes = notes;
        this.attachmentUrl = attachmentUrl;
    }

    public Stop() {

    }


    public int getStop_id() {
        return Stop_id;
    }
    public void setStop_id(int stop_id) {
        Stop_id = stop_id;
    }

    public Double getLat() {
        return lat;
    }
    public void setLat(Double lat) {
        this.lat = lat;
    }
    public Double getLng() {
        return lng;
    }
    public void setLng(Double lng) {
        this.lng = lng;
    }
    public int getDayIndex() {
        return dayIndex;
    }
    public void setDayIndex(int dayIndex) {
        this.dayIndex = dayIndex;
    }
    public int getOrderIndex() {
        return orderIndex;
    }
    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }
    public String getContactName() {
        return contactName;
    }
    public void setContactName(String contactName) {
        this.contactName = contactName;
    }
    public String getContactPhone() {
        return contactPhone;
    }
    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }
    public String getBookingRef() {
        return bookingRef;
    }
    public void setBookingRef(String bookingRef) {
        this.bookingRef = bookingRef;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public String getAttachmentUrl() {
        return attachmentUrl;
    }
    public void setAttachmentUrl(String attachmentUrl) {
        this.attachmentUrl = attachmentUrl;
    }

    public Tripbox getTripbox() {
        return tripbox;
    }

    public void setTripbox(Tripbox tripbox) {
        this.tripbox = tripbox;
    }


}
