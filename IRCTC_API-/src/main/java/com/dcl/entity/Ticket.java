package com.dcl.entity;

	import java.time.LocalDate;

	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import lombok.Data;

	@Data
	@Entity
	public class Ticket {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer ticketId;
	    private String pName;
	    private Integer pId;
	    private Double cost;
	    private String pFrom;
	    private String pTo;
	    private LocalDate journeyDate;
	    private String status;
	

}