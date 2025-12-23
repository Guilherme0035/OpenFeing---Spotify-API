
package spotifyIntegration.spotifyAPI.client;

import org.springframework.cloud.openfeign.FeignClient;
@FeignClient(name = "SpotifyAuthClient", url = "${spotify.auth.base-url}")
public interface AuthSpotifyClient {

}
