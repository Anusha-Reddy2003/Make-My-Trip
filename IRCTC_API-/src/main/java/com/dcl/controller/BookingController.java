package com.dcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.PassengerDTO;
import com.dcl.dto.TicketDTO;
//import com.dcl.entity.Passenger;
//import com.dcl.entity.Ticket;
import com.dcl.iservice.BookingService;

@RestController
public class BookingController {
	@Autowired
	private BookingService bservice;
	
	@PostMapping("/book")
	public ResponseEntity<TicketDTO> bookTicket(@RequestBody PassengerDTO pdto){
		TicketDTO tdto=bservice.bookTicket(pdto);
		return new ResponseEntity<TicketDTO>(tdto,HttpStatus.CREATED);
	}
	@GetMapping("/book/{ticketId}/data")
	public TicketDTO getTicket(@PathVariable Integer ticketId) {
		return bservice.getTicket(ticketId);
	}

}