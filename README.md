# OOP Library Lending System

A Java console application for managing library items, members, borrowing, and returns.

## Features
- Add Books, Magazines, and DVDs to one catalog.
- Register members with individual borrowing limits.
- Borrow and return items with checked `LibraryException` handling.
- List the full catalog and print a report.
- Bonus: search items by title and list available items only.

## OOP concepts demonstrated
- Encapsulation through private fields and validated methods.
- Abstraction through the abstract `LibraryItem` class.
- Inheritance through `Book`, `Magazine`, and `DVD`.
- Polymorphism and method overriding through `getType()` and `getLoanPeriodDays()`.
- Constructors and static counters.
- Collections: `Map`, `List`, and `Set`.
- Input validation and exception handling.

## Run in IntelliJ IDEA
1. Open this folder as a Java project.
2. Make sure a JDK is configured (JDK 17 or newer recommended).
3. Open `src/librarysystem/Main.java`.
4. Click the green Run icon beside `main`.

## Example test sequence
1. Add a Book named `Clean Code`, author `Robert Martin`, pages `450`.
2. Add a member with ID `M1`, name `Ali`, maximum items `3`.
3. List the catalog to see the generated item ID (for example `ITEM-1`).
4. Borrow that item using member ID `M1` and item ID `ITEM-1`.
5. Try borrowing the same item again to see the validation message.
6. Print the report, then return the item.
