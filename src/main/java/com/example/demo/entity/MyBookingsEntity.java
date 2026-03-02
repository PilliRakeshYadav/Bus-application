package com.example.demo.entity;

import java.time.LocalDate;

public class MyBookingsEntity {
    private String customerName;
    private String mobileNo;
    private LocalDate dob;
    private String email;

    private String busNo;
    private String from;
    private String to;
    private String travels;

    private int seatNo;
    private Double seatPrice;
    private LocalDate travelDate;

    // ✅ Getters and Setters
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getBusNo() { return busNo; }
    public void setBusNo(String busNo) { this.busNo = busNo; }

    public String getTravels() { return travels; }
    public void setTravels(String travels) { this.travels = travels; }

    public int getSeatNo() { return seatNo; }
    public void setSeatNo(int seatNo) { this.seatNo = seatNo; }

    public Double getSeatPrice() { return seatPrice; }
    public void setSeatPrice(Double seatPrice) { this.seatPrice = seatPrice; }

    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
}
