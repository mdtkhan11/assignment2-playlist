public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;
    public Playlist (String name, int capacity){
        if (name == null || name.isBlank()){
            this.name = "New playlist";
        }else{
            this.name = name;
        }
        if (capacity < 1 ){
            capacity = 1;
        } else if ( capacity > 100) {
            capacity = 100;
        }
        this.songs = new Song[capacity];
    }
    public String getName(){
        return name;
    }
    public int getCount(){
        return count;
    }
    public int getCapacity(){
        return songs.length;
    }
}
