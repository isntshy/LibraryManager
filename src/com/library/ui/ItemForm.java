package com.library.ui;

import com.library.model.*;
import javax.swing.*;
import java.awt.*;

final class ItemForm extends JPanel {
    private final JTextField title = new JTextField(24);
    private final JTextField author = new JTextField(24);
    private final JTextField year = new JTextField(8);
    private final JTextField issue = new JTextField("1", 8);
    private final JComboBox<String> type = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JComboBox<String> genre = new JComboBox<>(new String[]{
            "Fiction", "Nonfiction", "Fantasy", "Mystery", "Science Fiction", "Biography", "Other"});

    ItemForm(LibraryItem existing) {
        super(new GridLayout(0, 2, 8, 8));
        field("Item type", type);
        field("Title", title);
        field("Year", year);
        field("Author", author);
        field("Genre", genre);
        field("Issue number", issue);
        if (existing != null) {
            title.setText(existing.getTitle());
            year.setText(String.valueOf(existing.getYear()));
            if (existing instanceof Book book) {
                author.setText(book.getAuthor());
                genre.setSelectedItem(book.getGenre());
            } else if (existing instanceof Magazine magazine) {
                type.setSelectedIndex(1);
                issue.setText(String.valueOf(magazine.getIssueNumber()));
            }
            type.setEnabled(false);
        }
        type.addActionListener(e -> enableFields());
        enableFields();
    }

    private void field(String name, JComponent input) {
        JLabel label = new JLabel(name);
        label.setLabelFor(input);
        add(label);
        add(input);
    }

    private void enableFields() {
        boolean book = type.getSelectedIndex() == 0;
        author.setEnabled(book);
        genre.setEnabled(book);
        issue.setEnabled(!book);
    }

    private static int number(JTextField field, String label) {
        try {
            return Integer.parseInt(field.getText().strip());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
    }

    LibraryItem readItem() {
        int publicationYear = number(year, "Year");
        if (type.getSelectedIndex() == 0) {
            return new Book(title.getText(), author.getText(), publicationYear,
                    (String) genre.getSelectedItem());
        }
        return new Magazine(title.getText(), publicationYear, number(issue, "Issue number"));
    }
}
