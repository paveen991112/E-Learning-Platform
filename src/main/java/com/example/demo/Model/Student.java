package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name="Student")
public class Student {

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="Username cannot be blank")
	@Size(min=5,max=30,message="Username must be 5 and 30 charcters")
	private String username;
	
	@NotBlank(message="Email Cannot be blank")
	private String email;
	

	@NotBlank(message="Password cannot be blank")
	@Size(min=6,message="Password must be six characters")
	private String  password;
	
	

	@NotBlank(message="Confirm Password cannot be blank")
	@Size(min=6,message="Confirm Password must be six characters")
	private String  confirmPassword;
	
	public boolean isPasswordMatching() {
		return this.password.equals(this.confirmPassword);
		
	}
		
	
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


		public String getConfirmPassword() {
			return confirmPassword;
		}


		public void setConfirmPassword(String confirmPassword) {
			this.confirmPassword = confirmPassword;
		}	
	
}
