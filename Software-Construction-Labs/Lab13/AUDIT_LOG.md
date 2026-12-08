# Comment Audit Log
| Location | Problem | Correction |
|---|---|---|
| LibraryService.issueBook (manual's example) | Comment said it returns true; it returns an int | Javadoc states it returns copies remaining and may throw |
| LibraryService.returnBook | Behaviour for unknown titles was not documented | Javadoc now says the title is added with one copy |
| Loan.notifyOverdue | Could be read as checking the due date | Javadoc says the caller decides |
