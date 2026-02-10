package com.dcl.dto;
import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PassengerDTO {
	    private Integer pId;

	    @NotBlank(message = "**Passenger Name cannot be null")
	    private String pName;

	    @NotBlank(message = "**Source Location is Mandatory")
	    private String pFrom;

	    @NotBlank(message = "**Destination Location is Mandatory")
	    private String pTo;

	    @Future(message = "**Invalid Date")
	    @NotBlank(message = "**Journey Date is Mandatory")
	    private LocalDate journeyDate;

	    @NotBlank(message = "**Train Number is Mandatory")
	    private String trainNum;
}