package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Developer;
import com.example.demo.entity.Education;
import com.example.demo.entity.Experience;
import com.example.demo.entity.Strength;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.ElementCollection;

public class ProfileDTO {

	    private String name;
	    private String phone;
	    private String email;
	    private String dob;
	    private String dom;
	    private String noticePeriod;
	    
	  
//	    public List<String> getDev_type() {
//			return dev_type;
//		}
//		public void setDev_type(List<String> dev_type) {
//			this.dev_type = dev_type;
//		}
//		private List<String> dev_type;
	    
	    private List<Education> education;
	    
	    private List<Strength> strength;
	    
	    @JsonProperty("developer")
	    private List<Developer> developerExperience;

	    
	    
	    public List<Developer> getDeveloperExperience() {
			return developerExperience;
		}
		public void setDeveloperExperience(List<Developer> developerExperience) {
			this.developerExperience = developerExperience;
		}
		
	    
	    public List<Strength> getStrength() {
			return strength;
		}
		public void setStrength(List<Strength> strength) {
			this.strength = strength;
		}
		public List<Experience> getExperience() {
			return experience;
		}
		public void setExperience(List<Experience> experience) {
			this.experience = experience;
		}
		private List<Experience> experience;
	    
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getDob() {
			return dob;
		}
		public void setDob(String dob) {
			this.dob = dob;
		}
		public String getDom() {
			return dom;
		}
		public void setDom(String dom) {
			this.dom = dom;
		}
		public List<Education> getEducation() {
			return education;
		}
		public void setEducation(List<Education> education) {
			this.education = education;
		}
		public String getNoticePeriod() {
			return noticePeriod;
		}
		public void setNoticePeriod(String noticePeriod) {
			this.noticePeriod = noticePeriod;
		}
	
}
