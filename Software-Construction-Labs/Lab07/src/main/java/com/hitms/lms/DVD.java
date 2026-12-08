package com.hitms.lms;

/** A DVD that can be borrowed for 7 days. */
public class DVD extends LibraryItem {
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
