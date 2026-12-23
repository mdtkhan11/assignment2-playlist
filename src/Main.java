public class Main {
    public static void main(String[] args){
        Artist artist1 = new Artist("Kendrick Lamar", "Hip-hop", 2011);
        Artist artist2 = new Artist("A$AP Rocky", "Hip-hop", 2013);
        Song song1 = new Song("PRIDE.", artist1, 276);
        Song song2 = new Song("B***h, don't kill my vibe",artist1, 311);
        Song song3 = new Song("LPFJ2", artist2, 200);
        Song song4 = new Song("ファッション・キラ", artist2, 236);
        Song song5 = new Song("Medet Azimkhan", artist2, 111);
        Artist invalidArtist = new Artist("", null , -1);
        Song invalidSong = new Song("", null, -1);
        Playlist playlist1 = new Playlist("My playlist:", 10);
        Playlist playlist2 = new Playlist("My favourite: ", 10);
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist2.add(song2);
        playlist2.add(song4);
        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();
        song2.like();
        song2.like();
        song4.like();
        song3.like();
        playlist1.printReport();
        playlist2.printReport();
        System.out.println("Shared song plays: ");
        System.out.println("Playlist 1: " + playlist1.get(1).getPlays());
        System.out.println("Playlist 2: " + playlist2.get(0).getPlays());
        playlist1.moveUp(2);
        Song removed = playlist2.remove(1);
        System.out.println("Removed: " + removed);
        System.out.println("Most played: " + playlist1.mostPlayed());
        Song[] copy = playlist1.getSongs();
        copy[0] = null;
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println("Original playlist unchanged: " + (playlist1.get(0) != null));
    }
}

