package com.example.authorizationservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/auth")
@Validated
public class AuthorizationController {

    private final AuthorizationProperties props;

    public AuthorizationController(AuthorizationProperties props) {
        this.props = props;
    }

    /**
     * Validate via query params (GET)
     * Exemple: /auth/validate?username=user1&password=user1pass&role=USER
     */
    @GetMapping("/validate")
    public ResponseEntity<Boolean> validateGet(
            @RequestParam @NotBlank String username,
            @RequestParam @NotBlank String password,
            @RequestParam @NotBlank String role
    ) {
        boolean ok = check(username, password, role);
        if (ok) return ResponseEntity.ok(true);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(false);
    }

    /**
     * Validate via POST with JSON body
     */
    public static class AuthRequest {
        @NotBlank
        public String username;
        @NotBlank
        public String password;
        @NotBlank
        public String role;
        // getters/setters si vous n'utilisez pas champs publics
    }

    @PostMapping("/validate")
    public ResponseEntity<Boolean> validatePost(@Valid @RequestBody AuthRequest req) {
        boolean ok = check(req.username, req.password, req.role);
        if (ok) return ResponseEntity.ok(true);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(false);
    }

    private boolean check(String username, String password, String role) {
        // check user
        AuthorizationProperties.UserProperties user = props.getUser();
        if (user.getUsername() != null &&
                user.getUsername().equals(username) &&
                user.getPassword().equals(password) &&
                user.getRole().equalsIgnoreCase(role)) {
            return true;
        }

        // check admin
        AuthorizationProperties.UserProperties admin = props.getAdmin();
        if (admin.getUsername() != null &&
                admin.getUsername().equals(username) &&
                admin.getPassword().equals(password) &&
                admin.getRole().equalsIgnoreCase(role)) {
            return true;
        }

        return false;
    }
}
