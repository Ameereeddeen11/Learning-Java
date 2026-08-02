package Users;

import Information.Name;

public class Author extends User {
    // Declaration
    private String title;
    private String aboutAuthor;

    // Author constructor
    public Author(
            Name name,
            String title,
            String username,
            String password
    ) {
        super(username, password);
        this.title = title;
        this.name = name;
    }

    // Getters and Setters
    public String getAboutAuthor() {
        return aboutAuthor;
    }

    public void setAboutAuthor(String aboutAuthor) {
        this.aboutAuthor = aboutAuthor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}