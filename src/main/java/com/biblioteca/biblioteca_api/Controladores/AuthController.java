package com.biblioteca.biblioteca_api.Controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.biblioteca_api.seguridad.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
        public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
            String username = loginRequest.getUsername();
            String password = loginRequest.getPassword();

            if("admin".equals(username) && "1234".equals(password)) {
                String token = jwtUtil.generarToken(username);
                return ResponseEntity.ok(token);
            }
            return ResponseEntity.status(401).body("Usuario o contraseña inválidos");
        }

        public static class LoginRequest {
            private String username;
            private String password;

            // getters y setters
            public String getUsername() { return username; }
            public void setUsername(String username) { this.username = username; }
            public String getPassword() { return password; }
            public void setPassword(String password) { this.password = password; }
        }
}
