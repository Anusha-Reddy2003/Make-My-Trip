package com.dcl.dto;


import java.time.LocalDate;

import lombok.Data;
@Data
public class PassengerDTO {
	
	private Integer pId;
	private String pName;
	private String pFrom;
	private String pTo;
	private LocalDate journeyDate;
	private String trainNum;
	
	
}