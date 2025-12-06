package ro.qatester.api.models;

public class LoginResponse {

    private String status;
    private String message;
    private String token;
    private UserDetails user;

    // Getteri și Setteri (sau folosește Lombok @Data pentru a scăpa de ei)
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public String getToken() { return token; }
    public UserDetails getUser() { return user; }

    // Clasă internă pentru obiectul "user" din JSON
    public static class UserDetails {
        private int id; // Atentie la tipul de date (int sau String in functie de API)
        private String username;
        private String email;

        public int getId() { return id; }
        public String getUsername() { return username; }
        public String getEmail() { return email; }
    }
}