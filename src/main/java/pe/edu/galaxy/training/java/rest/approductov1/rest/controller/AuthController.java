package pe.edu.galaxy.training.java.rest.approductov1.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.config.security.JwtTokenProvider;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ApiResponse;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.AuthResponse;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.LoginRequest;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final JwtTokenProvider tokenProvider;

    public AuthController(JwtTokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        
        // SIMULACIÓN EMPRESARIAL (Hardcoded sin BD por ahora)
        if ("cristhian".equals(request.getUsername()) && "123456".equals(request.getPassword())) {
            
            // Si la credencial es correcta, generamos su Token
            String token = tokenProvider.generarToken(request.getUsername());
            
            return ResponseEntity.ok(
                    ApiResponse.success(new AuthResponse(token), "Autenticación exitosa")
            );
        }

        // Si falla la credencial
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.<AuthResponse>error("401", "Usuario o contraseña incorrectos"));
    }
}
