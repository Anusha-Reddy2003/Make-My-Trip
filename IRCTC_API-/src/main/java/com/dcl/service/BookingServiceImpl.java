package com.dcl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.dto.PassengerDTO;
import com.dcl.dto.TicketDTO;
import com.dcl.entity.Passenger;
import com.dcl.entity.Ticket;
import com.dcl.iservice.BookingService;
import com.dcl.mapper.PassengerMapper;
import com.dcl.mapper.TicketMapper;
import com.dcl.repo.PassengerRepo;
import com.dcl.repo.TicketRepo;

@Service
public class BookingServiceImpl implements BookingService{
	
	@Autowired
	private PassengerRepo Prepo;
	@Autowired
	private TicketRepo trepo;
	@Override
	public TicketDTO bookTicket(PassengerDTO pdto) {
		Passenger p=PassengerMapper.getEntity(pdto);
		p=Prepo.save(p);
		
		Ticket t=new Ticket();
		t.setCost(100000.0);
		t.setStatus("CONFIRMED");
		t.setPId(p.getpId());
		t.setJourneyDate(p.getJourneyDate());
		t.setPFrom(p.getPFrom());
		t.setPTo(p.getPTo());
		t.setPName(p.getPName());
		t=trepo.save(t);
		TicketDTO tdto=TicketMapper.getDto(t);
		return tdto;
		
	}
@Override
	public TicketDTO getTicket(Integer ticket_id) {
		Ticket t=trepo.findById(ticket_id).get();
		return TicketMapper.getDto(t);
	}

}