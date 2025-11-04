package com.example.authorizationservice;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "security.productcomposite")
public class AuthorizationProperties {

    private UserProperties user = new UserProperties();
    private UserProperties admin = new UserProperties();

    public static class UserProperties {
        private String username;
        private String password;
        private String role;

        // getters & setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }

    public UserProperties getUser() { return user; }
    public void setUser(UserProperties user) { this.user = user; }
    public UserProperties getAdmin() { return admin; }
    public void setAdmin(UserProperties admin) { this.admin = admin; }
}
