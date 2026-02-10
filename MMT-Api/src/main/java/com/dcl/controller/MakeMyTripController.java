package com.dcl.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.dcl.dto.PassengerDTO;
import com.dcl.dto.TicketDTO;
import com.dcl.iservice.BookingService;
@Controller

public class MakeMyTripController {
	
	    @Autowired
	    private BookingService bservice;

	    @GetMapping("/book")
	    public String book(Model m) {
	        m.addAttribute("passenger", new PassengerDTO());
	        return "BookTicket";
	    }
	    @PostMapping("/send")
	    public String sendInfo(@ModelAttribute PassengerDTO p,Model m) {
	    	TicketDTO t= bservice.bookTicket(p);
	    	m.addAttribute("message",
            "Ticket booked successfully. Your Ticket ID is: " + t.getTicketId());
	    	return "BookTicket";
	    }
	    
	    @GetMapping("/getTicket")
	    public String getticket(Model m) {
	    	m.addAttribute("ticket",new TicketDTO());
	    	return "GetTicket";
	    }
	    @GetMapping("/view")
	    public String viewTicket(@RequestParam("ticketId") Integer ticketId,Model m) {
	    	TicketDTO t = bservice.getTicket(ticketId);
	    	m.addAttribute("ticket",t);
	    	return "GetTicket";
	    }
	    

}