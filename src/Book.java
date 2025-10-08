class Book {
    String title;
    String author;
    String genre;
    int publishYear;
    double rating;

    public Book(String title, String author, String genre, int publishYear, double rating) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishYear = publishYear;
        this.rating = rating;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getPublishYear() { return publishYear; }
    public double getRating() { return rating; }
}
