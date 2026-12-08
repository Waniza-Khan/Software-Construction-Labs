package com.hitms.lms;

/** A Book that can be borrowed for 14 days. */
public class Book extends LibraryItem {
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}
