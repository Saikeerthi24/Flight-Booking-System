package com.flightbooking.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private LocalDate bookingDate;
	private String status;
	@OneToOne(mappedBy = "booking",cascade = CascadeType.ALL)
	private Payment payment;
	
	@JoinColumn
	@ManyToOne
	private Flight flight;
	
	@OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
	private List<Passenger> passengers;

}
