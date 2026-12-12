# Personal Library Manager

Jurel Yuman, G8

This Java Swing app keeps track of books and magazines. You can add an item, edit it, or remove it after confirming. Type part of a title or an author's name to search. Select an item to borrow or return it. Double click a row to see its details and who borrowed it. The collection starts empty each time you open the app.

## How to run it

1. Download the project ZIP from GitHub and extract it, or clone the repository.
2. Open the LibraryManager folder in IntelliJ IDEA.
3. Under **File > Project Structure > Project**, choose JDK 17 or newer.
4. Open `src/com/library/Main.java` and click the green Run button next to `main`.

## Running app

![Library table showing two books and the buttons for managing them](docs/screenshot.png)

## Class diagram

![Class diagram showing how the library, items, and window fit together](docs/uml.png)

## Project reflection

One tricky part of this app is keeping track of which book someone picked. Imagine there are two books in the table. If a search hides the first book, the second book moves to the top. It still has the same place in the library. When someone clicks Edit, the program checks which library item that row points to. A good way to test this is to search for one book, change its title, and then clear the search. Only that book should have a new title.

The class diagram helps explain how the rest works. A book and a magazine both have a title and a year. Abstraction lets the LibraryItem class describe what they have in common. Inheritance lets Book and Magazine use that code. A book adds an author and a genre. A magazine adds an issue number. When someone opens Details, the window calls the same method for either item. Each class gives its own answer. That is where the app uses polymorphism.

Encapsulation shows up when someone types a year. The year is private, and the class checks a new value before saving it. If someone types 1200, the old year stays in place. The Borrowable interface lists the actions needed for a loan. Editing a title keeps the same item in the library, so its borrower stays with it.

One lesson from testing is that it helps to try a mistake on purpose. Canceling a delete should leave the book on the screen. Clicking Edit with no row selected should show a message. Those small checks explain more about how the app works than adding one book and seeing it appear.
