package spotifyIntegration.spotifyAPI.client;


import feign.form.FormProperty;
import org.jspecify.annotations.Nullable;

public class LoginRequest {

    @FormProperty(value = "grant_type")
    private String granType;

    @FormProperty(value = "client_id")
    private String clientId;

    @FormProperty(value = "client_secret")
    private String clientSecret;

    public LoginRequest() {
    }

    public LoginRequest(String granType, String clientId, String clientSecret) {
        this.granType = granType;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    public String getGranType() {
        return granType;
    }

    public void setGranType(String granType) {
        this.granType = granType;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

}
