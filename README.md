# Personal Library Manager

A hand-written Java Swing desktop app for cataloging and lending books and magazines. The collection starts empty and lasts for the current session. Closing the window clears the collection.

## Run in IntelliJ IDEA

1. Extract the ZIP. Open the LibraryManager folder in IntelliJ IDEA.
2. Under File > Project Structure > Project, select an installed JDK 17 or newer, or use Download JDK.
3. Open src/com/library/Main.java and click the Run triangle beside main.

## Use the catalog

Choose **Add item** to enter a book or magazine. A book needs a title, author, publication year, and genre. A magazine needs a title, year, and positive issue number. Years range from 1450 through the current year.

Search matches any part of a title or book author as you type. Select a column heading to sort. **Clear** restores the full list. Select a row to edit, delete, borrow, or return it. Double-click it or choose **Details** to see its type-specific information and current borrower.

## Class relationships

```mermaid
classDiagram
    Borrowable <|.. LibraryItem
    LibraryItem <|-- Book
    LibraryItem <|-- Magazine
    Library "1" o-- "*" LibraryItem
    MainFrame --> Library
    MainFrame --> ItemForm
    MainFrame --> ItemTableModel
    ItemTableModel --> Library
    class LibraryItem {
        <<abstract>>
        -UUID id
        -String title
        -int year
        -String borrower
        +getDetails()* String
    }
    class Borrowable {
        <<interface>>
        +borrow(String name)
        +returnItem()
        +isBorrowed() boolean
    }
```

Library owns the collection. The table model reads directly from it. The details dialog calls getDetails() through a LibraryItem reference, so each subtype supplies its own description. Editing keeps the original item's ID and loan.

## Quick checks

- Add two books by the same author. Search for part of the author's name in a different case. Sort by year and edit the second visible row. Clear the search and verify the intended book changed.
- Try a blank title, blank author, decimal year, and year before 1450. Each should show an error and keep the form open for correction.
- Borrow an item. Cancel once, then retry with a name. Edit its title, open Details to verify the borrower, then return it.
- Add a magazine, double-click to check its issue number, and cancel a deletion before confirming it on a second attempt.
- Click Edit with no row selected. The app should ask you to select an item.
