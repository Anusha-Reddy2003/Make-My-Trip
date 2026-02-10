package com.dcl.mapper;

import org.springframework.beans.BeanUtils;

import com.dcl.dto.TicketDTO;
import com.dcl.entity.Ticket;

public class TicketMapper {
	public  static TicketDTO getDto(Ticket t) {
		TicketDTO tdto=new TicketDTO();
		BeanUtils.copyProperties(t, tdto);
		return tdto;
	}
	public static Ticket getEntity(TicketDTO tdto) {
		Ticket t= new Ticket();
		t.setPId(tdto.getPId());
		t.setPName(tdto.getPName());
	    t.setJourneyDate(tdto.getJourneyDate());
		t.setPFrom(tdto.getPFrom());
		t.setPTo(tdto.getPTo());
		t.setCost(tdto.getCost());
     	t.setStatus(tdto.getStatus());
		return t;
	}

}