// Day 055 · Nested, Inner, Local and Anonymous Classes
// Static nested and inner classes
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Iterator;

class Playlist implements Iterable<String> {
    static class Song {                             // static nested: no link to a Playlist object
        final String title;
        final int seconds;
        Song(String t, int s) { title = t; seconds = s; }
    }

    private final Song[] songs;
    private final String owner;

    Playlist(String owner, Song... songs) { this.owner = owner; this.songs = songs; }

    class SongIterator implements Iterator<String> {    // inner: uses the outer object's fields
        private int index = 0;
        public boolean hasNext() { return index < songs.length; }
        public String next() {
            Song s = songs[index++];
            return String.format("%s's #%d %s (%d:%02d)", Playlist.this.owner, index, s.title, s.seconds / 60, s.seconds % 60);
        }
    }

    public Iterator<String> iterator() { return new SongIterator(); }
}

public class Example1 {
    public static void main(String[] args) {
        Playlist.Song s1 = new Playlist.Song("Morning Raga", 412);
        Playlist p = new Playlist("Prasanna", s1, new Playlist.Song("Lo-fi Study", 185), new Playlist.Song("Monsoon", 254));
        for (String line : p) System.out.println(line);

        Playlist.SongIterator it = p.new SongIterator();     // creating an inner object from outside
        System.out.println("first again: " + it.next());
    }
}
