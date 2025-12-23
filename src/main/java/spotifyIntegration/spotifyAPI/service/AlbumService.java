
package spotifyIntegration.spotifyAPI.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import spotifyIntegration.spotifyAPI.client.AlbumResponse;
import spotifyIntegration.spotifyAPI.client.AlbumsSpotify;
import spotifyIntegration.spotifyAPI.client.LoginResponse;

import java.lang.reflect.Method;
import java.net.URI;
import java.util.List;

@Service
public class AlbumService {

    @Value("${spotify.auth.base-url}")
    private String baseUrl;

    @Value("${spotify.albums.base-url}")
    private String baseAlbunsUrl;

    @Value("${spotify.grant_type}")
    private String granType;

    @Value("${spotify.client.id}")
    private String clientId;

    @Value("${spotify.client.secret}")
    private String clientSecret;

    private final RestTemplate restTemplate = new RestTemplate();

    public LoginResponse getToken(){
        String authBaseUrl = baseUrl + "/api/token";

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type",granType);
        form.add("client_secret",clientSecret);
        form.add("client_id",clientId);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);

        ResponseEntity<LoginResponse> response = restTemplate.postForEntity(authBaseUrl,entity, LoginResponse.class);

        return response.getBody();
    }

   public AlbumResponse getAlbumsRelease(URI url, LoginResponse token){
        String baseUrlAlbums = baseAlbunsUrl + "/v1/browse/new-releases";

        HttpHeaders headersAlbums = new HttpHeaders();
        headersAlbums.setContentType(MediaType.APPLICATION_JSON);
        headersAlbums.setBearerAuth(token.getAccessToken());

        HttpEntity<Void> albumsEntity = new HttpEntity<>(headersAlbums);

        ResponseEntity<AlbumResponse> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                albumsEntity,
                AlbumResponse.class
        );

        return response.getBody();

   }

}
