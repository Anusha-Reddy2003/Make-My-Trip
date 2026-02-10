package com.dcl.dto;
import java.time.LocalDate;

import lombok.Data;

@Data

public class TicketDTO {
	
		private Integer ticketId;
		private String pName;
		private Integer pId;
		private Double cost;
		private String pFrom;
		private String pTo;
		private LocalDate journeyDate;
		private String status;

}