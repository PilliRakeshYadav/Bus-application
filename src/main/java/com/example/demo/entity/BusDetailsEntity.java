package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bus_details")
public class BusDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bus_id")
    private Long busId;

    @Column(name = "bus_no")
    private String busNo;
    
    @Column(name = "from_location")
    private String from;
    
    @Column(name = "to_location")
    private String to;
    
    private String state;
    
    @Column(name = "bus_type")
    private String busType;   // AC / NON_AC

    @Column(name = "seat_type")
    private String seatType;  // SLEEPER / SEATER

    @Column(name = "travels")
    private String travels;
    
    @Column(name = "departureTime")
    private String departureTime;
    
    @Column(name = "arrivalTime")
    private String arrivalTime; 
    
    @Column(name = "ticketPrice")
    private Integer ticketPrice;


    // getters & setters
    public Long getBusId() { return busId; }
    public void setBusId(Long busId) { this.busId = busId; }

    public String getBusNo() { return busNo; }
    public void setBusNo(String busNo) { this.busNo = busNo; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
	public String getBusType() {
		return busType;
	}
	public void setBusType(String busType) {
		this.busType = busType;
	}
	public String getSeatType() {
		return seatType;
	}
	public void setSeatType(String seatType) {
		this.seatType = seatType;
	}
	public String getTravels() {
		return travels;
	}
	public void setTravels(String travels) {
		this.travels = travels;
	}
	public String getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}
	public String getArrivalTime() {
		return arrivalTime;
	}
	public void setArrivalTime(String arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	public Integer getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(Integer ticketPrice) {
		this.ticketPrice = ticketPrice;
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
