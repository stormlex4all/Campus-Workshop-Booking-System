package org.example.campusworkshopbookingsystem.workshop;

/**
 * Optional filters for GET /workshops (team-of-three).
 * Bound from the query string, so the entered values are shown again after searching.
 */
public class WorkshopFilter {

    private String category;
    private String title;
    private String presenter;

    public boolean isActive() {

        return clean(category) != null
            || clean(title) != null
            || clean(presenter) != null;
    }

    /** Blank input means "not supplied". */
    static String clean(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPresenter() {
        return presenter;
    }

    public void setPresenter(String presenter) {
        this.presenter = presenter;
    }
}