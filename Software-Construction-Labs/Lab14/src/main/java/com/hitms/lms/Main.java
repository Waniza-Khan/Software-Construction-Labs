package com.hitms.lms;

/** Demo: add, issue, return and an overdue notification. */
public class Main {
    public static void main(String[] args) throws BookUnavailableException {
        LibraryService service = new LibraryService();
        System.out.println("Added, copies = " + service.addBook("Clean Code", 2));
        System.out.println("Issued, copies = " + service.issueBook("Clean Code"));
        System.out.println("Returned, copies = " + service.returnBook("Clean Code"));

        LibraryItem item = LibraryItemFactory.createLibraryItem("book", "Clean Code", "B-001");
        Loan loan = new Loan(item, "Waniza Khan");
        loan.addObserver((i, name) -> System.out.println("[OVERDUE] " + name + ": " + i));
        loan.notifyOverdue();
    }
}
