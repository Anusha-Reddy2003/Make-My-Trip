package com.dcl.entity;

	import java.time.LocalDate;

	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import lombok.Data;

	@Data
	@Entity
	public class Passenger {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer pId;
	    private String pName;
	    private String pFrom;
	    private String pTo;
	    private LocalDate journeyDate;
	    private String trainNum;
		public Integer getpId() {
			return pId;
		}
//		public void setpId(Integer pId) {
//			this.pId = pId;
//		}
//		public String getpName() {
//			return pName;
//		}
//		public void setpName(String pName) {
//			this.pName = pName;
//		}
//		public String getpFrom() {
//			return pFrom;
//		}
//		public void setpFrom(String pFrom) {
//			this.pFrom = pFrom;
//		}
//		public String getpTo() {
//			return pTo;
//		}
//		public void setpTo(String pTo) {
//			this.pTo = pTo;
//		}
//		public LocalDate getJourneyDate() {
//			return journeyDate;
//		}
//		public void setJourneyDate(LocalDate journeyDate) {
//			this.journeyDate = journeyDate;
//		}
//		public String getTrainNum() {
//			return trainNum;
//		}
//		public void setTrainNum(String trainNum) {
//			this.trainNum = trainNum;
//		}
//	    
//	    
	    
	    
	
	

}