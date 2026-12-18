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
    public String getTitle(){
        return title;
    }
    public Artist getArtist(){
        return artist;
    }
    public int getSeconds(){
        return seconds;
    }
    public int getPlays(){
        return  plays;
    }
    public int getLikes(){
        return likes;
    }
    public void play(){
        plays++;
    }
    public boolean like(){
        if (likes == plays){
            return false;
        }else{
            likes++;
            return true;
        }
    }
    public double likeRate(){
        if (plays == 0){
            return 0.0;
        }
        return  (double) likes / plays;
    }
    public String duration(){
        if (seconds == 0){
            return "-:--";
        }
        int m;
        int s;
        m = seconds / 60;
        s = seconds % 60;
        return String.format("%d:%02d", m , s);
    }
    public String toString(){
        return title + " " + artist.getName() + " duration: " + duration() + " plays: " + plays +" likes: " + likes;
    }
}
