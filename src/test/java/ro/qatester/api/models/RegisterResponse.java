package ro.qatester.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RegisterResponse {
    private String status;
    private String message;

    @JsonProperty("user_id")
    private String userId;       // Mapăm "user_id" din JSON la "userId" în Java

    @JsonProperty("api_key")
    private String apiKey;

    @JsonProperty("username")
    private String username;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public String getUserId() { return userId; }
    public String getApiKey() { return apiKey; }
    public String getUsername() { return username; }
}
