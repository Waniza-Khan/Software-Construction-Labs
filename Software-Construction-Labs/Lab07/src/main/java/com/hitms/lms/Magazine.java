package com.hitms.lms;

/** A Magazine that can be borrowed for 3 days. */
public class Magazine extends LibraryItem {
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}
