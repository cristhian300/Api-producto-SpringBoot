package pe.edu.galaxy.training.java.rest.approductov1.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
	private String accessToken;
    
	private String tokenType = "Bearer";
	
	public AuthResponse(String accessToken) {
		 
		this.accessToken = accessToken;
	}
}
