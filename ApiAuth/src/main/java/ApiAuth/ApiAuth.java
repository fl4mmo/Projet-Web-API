package ApiAuth;

public class ApiAuth {
    private String apiKey;
    private String apiSecret;
    public ApiAuth(String apiKey, String apiSecret) {
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
    }
    public String getApiKey() {
        return apiKey;
    }
    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
    public String getApiSecret() {
        return apiSecret;
    }
    public void setApiSecret(String apiSecret) {
        this.apiSecret = apiSecret;
    }
    @Override
    public String toString() {
        return "ApiAuth{" + "apiKey=" + apiKey + ", apiSecret=" + apiSecret + '}';
    }

}
