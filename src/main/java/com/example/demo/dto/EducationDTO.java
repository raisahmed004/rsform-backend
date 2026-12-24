package com.example.demo.dto;

import java.time.LocalDate;

public class EducationDTO {
	
	    private String qualification;	  
		private String university;	
		private String specialization;
	    private String year;
	    private String mode;   
	    private String percentage;
	    private LocalDate startDate; // e.g., 2009-06-01
	    private LocalDate endDate; 
	    private String gapDuration;
	    
	    public LocalDate getStartDate() {
			return startDate;
		}

		public void setStartDate(LocalDate startDate) {
			this.startDate = startDate;
		}

		public LocalDate getEndDate() {
			return endDate;
		}

		public void setEndDate(LocalDate endDate) {
			this.endDate = endDate;
		}

		public String getGapDuration() {
			return gapDuration;
		}

		public void setGapDuration(String gapDuration) {
			this.gapDuration = gapDuration;
		}
		
    // getters and setters
	    
	    
	    public String getUniversity() {
				return university;
			}
	    
	  public void setUniversity(String university) {
				this.university = university;
			}
			
		public String getQualification() {
			return qualification;
		}
		public void setQualification(String qualification) {
			this.qualification = qualification;
		}
	
		public String getSpecialization() {
			return specialization;
		}
		public void setSpecialization(String specialization) {
			this.specialization = specialization;
		}
		public String getYear() {
			return year;
		}
		public void setYear(String year) {
			this.year = year;
		}
		public String getMode() {
			return mode;
		}
		public void setMode(String mode) {
			this.mode = mode;
		}
		public String getPercentage() {
			return percentage;
		}
		public void setPercentage(String percentage) {
			this.percentage = percentage;
		}
	    
	    
}

