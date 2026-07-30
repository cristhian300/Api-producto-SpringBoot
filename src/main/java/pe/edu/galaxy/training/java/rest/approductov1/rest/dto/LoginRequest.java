package pe.edu.galaxy.training.java.rest.approductov1.rest.dto;

import lombok.Data;

@Data
public class LoginRequest {
	private String username;
    private String password;
}
