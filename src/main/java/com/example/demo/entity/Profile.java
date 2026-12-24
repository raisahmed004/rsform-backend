package com.example.demo.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


@Entity
@Table(name="profile")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;    
    
   // @NotBlank(message = "Name cannot be blank")
    //@Size(min = 2, max = 20, message = "Name must be between 2 and 20 characters")
    //@Pattern(regexp = "^[A-Za-z ]+$", message = "Name cannot contain numbers or special characters")
    private String name;

 //   @NotBlank(message = "Phone number cannot be blank")
 //   @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phone;

 //   @NotBlank(message = "Email cannot be blank")
 //   @Email(message = "Invalid email format")
    
    private String email;
    private String dob;
    private String dom;
    private String noticePeriod;
    
 
    
//    @ElementCollection(fetch = FetchType.EAGER)
//    private List<String> dev_type = new ArrayList<>();
    
    public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	private String filename;
    private String filepath;
    
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "education_id") // correct foreign key name in child table
    private List<Education> education = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "experience_id") // correct foreign key name in child table
   
    private List<Experience> experience = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "strength_id") // correct foreign key name in child table   
    private List<Strength> strength = new ArrayList<>();
  
   
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "developer_id") // correct foreign key name in child table
    private List<Developer> developer = new ArrayList<>();

    
    public List<Developer> getDeveloper() {
		return developer;
	}

	public void setDeveloper(List<Developer> developer) {
		this.developer = developer;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

//	public List<String> getDev_type() {
//		return dev_type;
//	}
//
//	public void setDev_type(List<String> dev_type) {
//		this.dev_type = dev_type;
//	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

    public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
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

	public String getNoticePeriod() {
		return noticePeriod;
	}

	public void setNoticePeriod(String noticePeriod) {
		this.noticePeriod = noticePeriod;
	}

	public void setEmail(String email) {
		this.email = email;
	}

//	public List<Developer> getDeveloperExperience() {
//		return developerExperience;
//	}
//
//	public void setDeveloperExperience(List<Developer> developerExperience) {
//		this.developerExperience = developerExperience;
//	}

	

//    @ElementCollection(fetch = FetchType.EAGER)
//    private Set<String> roles = new HashSet<>();

	
}
