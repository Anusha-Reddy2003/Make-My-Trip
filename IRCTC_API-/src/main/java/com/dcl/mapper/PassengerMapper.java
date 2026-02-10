package com.dcl.mapper;

import org.springframework.beans.BeanUtils;

import com.dcl.dto.PassengerDTO;
import com.dcl.entity.Passenger;

public class PassengerMapper {
	
	public static PassengerDTO getDto(Passenger p) {
		PassengerDTO pdto=new PassengerDTO();
		BeanUtils.copyProperties(p, pdto);
		return pdto;
	}
public static Passenger getEntity(PassengerDTO pdto) {
	Passenger p=new Passenger();
	p.setPName(pdto.getPName());
	p.setPFrom(pdto.getPFrom());
	p.setPTo(pdto.getPTo());
	p.setJourneyDate(pdto.getJourneyDate());
	p.setTrainNum(pdto.getTrainNum());
	return p;
	
}
}