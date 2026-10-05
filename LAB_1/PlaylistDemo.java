
public class PlaylistDemo {
    public static void main(String[] args) {
        System.out.println("=== Playlist Track Demo ===\n");

        // 1. Default constructor
        System.out.println("Default Track: ");
        Track t1 = new Track();
        System.out.println(t1);
        System.out.println();

        // 2. Title-only constructor
        System.out.println("Title-only track:");
        Track t2 = new Track("Neon Lights");
        System.out.println(t2);
        System.out.println();

        // 3. Title + artist constructor
        System.out.println("Title + Artist Track:");
        Track t3 = new Track("Ocean Drive", "Midnight Pulse");
        System.out.println(t3);
        System.out.println();

        // 4. Full constructor
        System.out.println("Full Track (non-explicit):");
        Track t4 = new Track("Raindrop Waltz", "Clara Voss", 210, false);
        System.out.println(t4);
        System.out.println();

        // negatif süre
        System.out.println("Invalid Duration Test:");
        Track t5 = new Track("Broken Clock", "Static Noise", -45, false);
        System.out.println(t5);
        System.out.println();

        // 6. Getter test
        System.out.println("Getter Test:");
        Track t6 = new Track("Stardust", "Stellar Echo", 242, true);
        System.out.println("Title:     " + t6.getTitle());
        System.out.println("Artist:    " + t6.getArtist());
        System.out.println("Duration:  " + t6.getDurationFormatted());
        System.out.println("Explicit:  " + t6.isExplicit());
    }
}