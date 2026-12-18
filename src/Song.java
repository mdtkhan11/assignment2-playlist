public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays = 0;
    private int likes = 0;
    public Song(String title, Artist artist, int seconds){
        if (title == null || title.isBlank()){
            this.title = "Untitled";
        }else{
            this.title = title;
        }
        if (artist == null){
            this.artist = new Artist(null,null, 0);
        }else {
            this.artist = artist;
        }
        if (seconds >= 1 && seconds <= 3600){
            this.seconds = seconds;
        }else{
            this.seconds = 0;
        }
    }
}
