package com.example.demo.entity;



import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users") // PostgreSQL table name
@Data
@NoArgsConstructor
@AllArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment in Postgres
    private Long id;

 //   @Column(nullable = false, unique = true)
    private String username;

  //  @Column(nullable = false)
    private String password;

 //   @Column(nullable = false, unique = true)
    private String email;

   // @Column(nullable = false, unique = true)
    private String phone;

    @Column
    private String emailOtp;

    //@Column
   // private String phoneOtp;
    
//    @ElementCollection(fetch = FetchType.EAGER)
//    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
//    @Enumerated(EnumType.STRING)
//    
//    private Set<Role> roles = new HashSet<>();
//    
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "users_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();
    
    
    // Constructors, Getters, Setters
    
    
    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    
    public void addRole(Role role) {
        this.roles.add(role);
    }

 public Set<Role> getRoles() {
        return roles;
    }
    
    
    
    
//    @Enumerated(EnumType.STRING)
//    private Role role;
//    

//	public Role getRole() {
//		return role;
//	}
//
//	public void setRole(Role role) {
//		this.role = role;
//	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmailOtp() {
		return emailOtp;
	}

	public void setEmailOtp(String emailOtp) {
		this.emailOtp = emailOtp;
	}

//	public String getPhoneOtp() {
//		return phoneOtp;
//	}
//
//	public void setPhoneOtp(String phoneOtp) {
//		this.phoneOtp = phoneOtp;
//	}
}
