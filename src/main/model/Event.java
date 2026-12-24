package model;

import java.util.Calendar;
import java.util.Date;

/** Represents an application event. */
public class Event {
    private static final int HASH_CONSTANT = 13;
    private Date dateLogged;
    private String description;

    public Event(String description) {
        dateLogged = Calendar.getInstance().getTime();
        this.description = description;
    }

    public Date getDate() { return dateLogged; }
    public String getDescription() { return description; }

    @Override
    public boolean equals(Object other) {
        if (other == null || other.getClass() != this.getClass()) return false;
        Event otherEvent = (Event) other;
        return dateLogged.equals(otherEvent.dateLogged)
                && description.equals(otherEvent.description);
    }

    @Override
    public int hashCode() { return HASH_CONSTANT * dateLogged.hashCode() + description.hashCode(); }

    @Override
    public String toString() { return dateLogged + "\n" + description; }
}
