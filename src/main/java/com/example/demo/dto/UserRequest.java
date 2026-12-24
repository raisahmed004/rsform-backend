package com.example.demo.dto;

public class UserRequest {
	
	   	private String email;
	    private String emailOtp;
	    private String mobile;
	    private String mobileOtp;
	    private String password;
	    private String confirmPassword;
	    
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getEmailOtp() {
			return emailOtp;
		}
		public void setEmailOtp(String emailOtp) {
			this.emailOtp = emailOtp;
		}
		public String getMobile() {
			return mobile;
		}
		public void setMobile(String mobile) {
			this.mobile = mobile;
		}
		public String getMobileOtp() {
			return mobileOtp;
		}
		public void setMobileOtp(String mobileOtp) {
			this.mobileOtp = mobileOtp;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getConfirmPassword() {
			return confirmPassword;
		}
		public void setConfirmPassword(String confirmPassword) {
			this.confirmPassword = confirmPassword;
		}
	
	
  
}

