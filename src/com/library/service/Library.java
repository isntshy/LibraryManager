package com.library.service;

import com.library.model.*;
import java.util.*;

public final class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        Objects.requireNonNull(item);
        if (items.contains(item)) throw new IllegalArgumentException("Item already in collection.");
        items.add(item);
    }

    public int size() { return items.size(); }
    public LibraryItem get(int index) { return items.get(index); }
    public List<LibraryItem> getAll() { return List.copyOf(items); }
    public void remove(int index) { items.remove(index); }

    // The form constructs a fully validated draft before changing the stored item.
    public void update(int index, LibraryItem draft) {
        LibraryItem item = get(index);
        if (item instanceof Book book && draft instanceof Book changes) {
            book.setAuthor(changes.getAuthor());
            book.setGenre(changes.getGenre());
        } else if (item instanceof Magazine magazine && draft instanceof Magazine changes) {
            magazine.setIssueNumber(changes.getIssueNumber());
        } else {
            throw new IllegalArgumentException("Keep the selected item's type when editing.");
        }
        item.setTitle(draft.getTitle());
        item.setYear(draft.getYear());
    }

    public void borrow(int index, String name) { get(index).borrow(name); }
    public void returnItem(int index) { get(index).returnItem(); }

    public boolean matches(int index, String keyword) {
        String query = keyword.strip().toLowerCase(Locale.ROOT);
        LibraryItem item = get(index);
        return item.getTitle().toLowerCase(Locale.ROOT).contains(query)
                || item instanceof Book book && book.getAuthor().toLowerCase(Locale.ROOT).contains(query);
    }

    public List<LibraryItem> search(String keyword) {
        List<LibraryItem> results = new ArrayList<>();
        for (int i = 0; i < size(); i++) {
            if (matches(i, keyword)) results.add(get(i));
        }
        return List.copyOf(results);
    }
}
