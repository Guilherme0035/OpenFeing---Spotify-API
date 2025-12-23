
package spotifyIntegration.spotifyAPI.client;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginResponse {
    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("token_type")
    private String tokenType;
    public String getAccessToken() { return accessToken; }

}
