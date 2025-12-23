package spotifyIntegration.spotifyAPI.client;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class AlbumResponse {

    private AlbumsSpotify albums;


    public AlbumResponse() {
    }

    public AlbumResponse(AlbumsSpotify albums) {
        this.albums = albums;
    }

    public AlbumsSpotify getAlbums() {
        return albums;
    }

    public void setAlbums(AlbumsSpotify albums) {
        this.albums = albums;
    }
}
