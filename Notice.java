/*
 * Notice.java
 * Represents a notice board announcement.
 * Simple class with encapsulation.
 */
public class Notice {

    private String title;
    private String message;
    private String date;

    // Constructor
    public Notice(String title, String message, String date) {
        this.title   = title;
        this.message = message;
        this.date    = date;
    }

    // Getters
    public String getTitle()   { return title;   }
    public String getMessage() { return message; }
    public String getDate()    { return date;    }

    @Override
    public String toString() {
        return "\n  [" + date + "] " + title + "\n  → " + message;
    }
}
