package com.dcl.iservice;
	import com.dcl.dto.PassengerDTO;
	import com.dcl.dto.TicketDTO;
//	import com.dcl.entity.Passenger;
//	import com.dcl.entity.Ticket;

	public interface BookingService {
	    public TicketDTO bookTicket(PassengerDTO pdto);
	    public TicketDTO getTicket(Integer ticket_id);
	

}