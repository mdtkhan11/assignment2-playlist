public class LabTests {
    static int passed = 0;
    static int failed = 0;
    public static void check(String name, boolean condition){
        if (condition){
            System.out.println("PASS:"  + name);
            passed++;
        }else{
            System.out.println("FAIL: " + name);
            failed++;
        }
    }
    public static void main(String[] args) {
        Artist artist = new Artist("Travis Scott", "Pop", 2018);
        check("Artist name", artist.getName().equals("Travis Scott"));
        check("Artist active", artist.isActiveIn(2020));
        Song song = new Song("Goosebumps", artist, 185);
        song.play();
        check("Song play", song.getPlays() == 1);
        check("Song like", song.like() == true);
        check("Song duration", song.duration().equals("3:05"));
        Artist oldArtist = new Artist("Old", "Rock", 1900);
        Artist newArtist = new Artist("New", "Pop", 2026);
        check("Artist year 1900", oldArtist.getDebutYear() == 1900);
        check("Artist year 2026", newArtist.getDebutYear() == 2026);
        Song minSong = new Song("Min", artist, 1);
        Song maxSong = new Song("Max", artist, 3600);
        check("Minimum song duration", minSong.getSeconds() == 1);
        check("Maximum song duration", maxSong.getSeconds() == 3600);
        Playlist small = new Playlist("Small", 0);
        Playlist large = new Playlist("Large", 101);
        check("Minimum capacity", small.getCapacity() == 1);
        check("Maximum capacity", large.getCapacity() == 100);
        Artist invalidArtist = new Artist(null, "", -1);
        check("Invalid artist name", invalidArtist.getName().equals("Unknown artist"));
        check("Invalid artist genre", invalidArtist.getGenre().equals("other"));
        check("Invalid artist year", invalidArtist.getDebutYear() == 0);
        Song invalidSong = new Song("", null, 0);
        check("Invalid song title", invalidSong.getTitle().equals("Untitled"));
        check("Invalid song artist", invalidSong.getArtist().getName().equals("Unknown artist"));
        check("Invalid song duration", invalidSong.getSeconds() == 0);
        Playlist playlist = new Playlist("Test", 2);
        Song song1 = new Song("Song 1", artist, 100);
        Song song2 = new Song("Song 2", artist, 200);
        check("Add song", playlist.add(song1));
        check("Duplicate song", !playlist.add(song1));
        check("Add second song", playlist.add(song2));
        check("Playlist full", !playlist.add(new Song("Song 3", artist, 300)));
        check("Invalid get index", playlist.get(-1) == null);
        check("Invalid remove index", playlist.remove(5) == null);
        check("Invalid moveUp", !playlist.moveUp(0));
        check("Valid moveUp", playlist.moveUp(1));
        check("Valid remove", playlist.remove(1) == song1);
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", playlist.get(0) != null);
        System.out.println("--------------------");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("--------------------");
    }
}
