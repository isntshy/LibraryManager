package com.library.model;

public final class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int year, int issueNumber) {
        super(title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() { return issueNumber; }
    public void setIssueNumber(int number) {
        if (number < 1) throw new IllegalArgumentException("Issue must be a positive whole number.");
        issueNumber = number;
    }

    @Override public String getDetails() {
        return toString() + "\nMagazine issue: " + issueNumber;
    }
}
