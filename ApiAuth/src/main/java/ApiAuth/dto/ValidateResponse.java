package ApiAuth.dto;

public class ValidateResponse {
    private String username;

    public ValidateResponse() {
    }

    public ValidateResponse(String username) {
        this.username = username;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}