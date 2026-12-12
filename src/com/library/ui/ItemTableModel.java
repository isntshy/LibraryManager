package com.library.ui;

import com.library.model.*;
import com.library.service.Library;
import javax.swing.table.AbstractTableModel;

final class ItemTableModel extends AbstractTableModel {
    private final Library library;
    private final String[] columns = {"Title", "Author", "Year", "Genre", "Status"};

    ItemTableModel(Library library) { this.library = library; }
    @Override public int getRowCount() { return library.size(); }
    @Override public int getColumnCount() { return columns.length; }
    @Override public String getColumnName(int column) { return columns[column]; }
    @Override public Class<?> getColumnClass(int column) {
        return column == 2 ? Integer.class : String.class;
    }

    @Override public Object getValueAt(int row, int column) {
        LibraryItem item = library.get(row);
        return switch (column) {
            case 0 -> item.getTitle();
            case 1 -> item instanceof Book book ? book.getAuthor() : "\u2014";
            case 2 -> item.getYear();
            case 3 -> item instanceof Book book ? book.getGenre() : "Magazine";
            case 4 -> item.getStatus();
            default -> throw new IndexOutOfBoundsException(column);
        };
    }
}
