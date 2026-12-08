# LMS Project: Maintenance Guide

## Build
mvn clean install

## Test
mvn test

## Run
java -cp target/classes com.hitms.lms.Main

## API docs
mvn javadoc:javadoc

## Notes for contributors
- Checked exceptions extend Exception and carry a clear message.
- Register new LibraryItem subtypes in LibraryItemFactory.
- Loan does not check dates; the caller decides when to call notifyOverdue().
