/**
 * Track.java
 * Represents a single music track in a streaming playlist.
 *
 * Your Name:        Mehmed Akif Daldal
 * Your Student ID:  250444057
 * Your Date:        05.10.2026
 */
public class Track {

    // -------------------------------------------------------
    //
    // -------------------------------------------------------
    private String  title;
    private String  artist;
    private int     durationSeconds;
    private boolean isExplicit;

    // -------------------------------------------------------
    // TODO 1: Full constructor (all four parameters).
    //         Validate durationSeconds — must be >= 0.
    // -------------------------------------------------------
    public Track(String title, String artist, int durationSeconds, boolean isExplicit) {
        this.title = title;
        this.artist = artist;
        if (durationSeconds >= 0) {
            this.durationSeconds = durationSeconds;
        } else {
            System.out.println("Warning: Invalid duration. Setting to 0.");
            this.durationSeconds = 0;
        }
        this.isExplicit = isExplicit;
    }

    // -------------------------------------------------------
    // TODO 2: Title + artist constructor.
    //         Delegate to the full constructor using this(...).
    // -------------------------------------------------------
    public Track(String title, String artist) {
        this(title, artist, 0, false);
    }

    // -------------------------------------------------------
    // TODO 3: Title-only constructor.
    //         Delegate to the full constructor using this(...).
    // -------------------------------------------------------
    public Track(String title) {
        this(title, "Unknown artist", 0, false);
    }

    // -------------------------------------------------------
    // TODO 4: Default constructor.
    //         Delegate to the full constructor using this(...).
    // -------------------------------------------------------
    public Track() {
        this("Unknown title", "Unknown Artidt", 0, false);
    }

    // -------------------------------------------------------
    // TODO 5: Getters for all four fields.
    // -------------------------------------------------------
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public boolean isExplicit() {
        return isExplicit;
    }

    // -------------------------------------------------------
    // TODO 6: getDurationFormatted()
    //         Returns duration as "m:ss" — ex., 225 seconds -> "3:45"
    // -------------------------------------------------------
    public String getDurationFormatted() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return minutes + ":" + String.format("%02d", seconds);
    }

    // -------------------------------------------------------
    // TODO 7: toString()
    //         Returns: "\"Title\" by Artist [m:ss] [EXPLICIT]"
    // -------------------------------------------------------
    @Override
    public String toString() {
        String summary = "\"" + title + "\" by " + artist + " [" + getDurationFormatted() + "]";
        if (isExplicit) {
            summary += " [EXPLICIT]";
        }
        return summary;
    }
}