package spotifyIntegration.spotifyAPI.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "AlbumSpotifyClient",url = "${spotify.albums.base-url}")
public interface AlbumSpotifyClient {

}
