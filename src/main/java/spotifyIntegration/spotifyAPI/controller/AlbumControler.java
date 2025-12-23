
package spotifyIntegration.spotifyAPI.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spotifyIntegration.spotifyAPI.client.AlbumResponse;
import spotifyIntegration.spotifyAPI.client.AlbumsSpotify;
import spotifyIntegration.spotifyAPI.client.LoginResponse;
import spotifyIntegration.spotifyAPI.service.AlbumService;

import java.net.URI;

@RestController
@RequestMapping("spotify/api")
public class AlbumControler {

    private final AlbumService albumService;

    @Value("${spotify.albums.base-url}")
    private URI baseAlbunsUrl;

    public AlbumControler(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping(value = "/token",produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> getToken(){
        LoginResponse token = albumService.getToken();
        return ResponseEntity.ok(token.getAccessToken());
    }

    @GetMapping(value = "/albums", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AlbumsSpotify> getAlbumsRelease(){

        AlbumResponse AlbumsRelease = albumService.getAlbumsRelease(URI.create(baseAlbunsUrl + "/v1/browse/new-releases"), albumService.getToken());

        return ResponseEntity.ok(AlbumsRelease.getAlbums());
    }

}
