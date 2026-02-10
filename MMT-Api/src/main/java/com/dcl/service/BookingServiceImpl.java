package com.dcl.service;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.dcl.dto.PassengerDTO;
import com.dcl.dto.TicketDTO;
//import com.dcl.entity.Ticket;
import com.dcl.iservice.BookingService;

@Service	
	public class BookingServiceImpl implements BookingService {

	    private static final String POST_URL = "http://localhost:8081/book";
	    private static final String GET_URL  = "http://localhost:8081/book/{ticketId}";

	    private final WebClient client = WebClient.create();

	    @Override
	    public TicketDTO bookTicket(PassengerDTO pdto) {
	        return client.post()
	                .uri(POST_URL)
	                .bodyValue(pdto)
	                .retrieve()
	                .bodyToMono(TicketDTO.class)
	                .block();
	    }

	    @Override
	    public TicketDTO getTicket(Integer ticketId) {
	    	 return client.get()
	                 .uri(GET_URL, ticketId)
	                 .retrieve()
	                 .bodyToMono(TicketDTO.class)
	                 .block();
	        
	    }
}