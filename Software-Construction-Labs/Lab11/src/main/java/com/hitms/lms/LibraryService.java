package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/** Keeps count of the available copies of each title. */
public class LibraryService {
    private final Map<String, Integer> catalogue = new HashMap<>();

    /**
     * Adds copies of a title.
     *
     * @param title the book title
     * @param copies number of copies to add
     * @return copies now available
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of the given title.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if no copies of title are available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy. A title not in the catalogue is added with one copy.
     *
     * @param title the title being returned
     * @return copies now available
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
