package com.hitms.lms;

/** Callback for overdue loans. */
@FunctionalInterface
public interface LoanObserver {
    void onOverdue(LibraryItem item, String memberName);
}
