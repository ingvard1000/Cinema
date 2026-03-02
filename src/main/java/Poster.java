public class Poster {
    private int releaseDate;
    private int ageCategory;
    private String cinemaName;
    private String genre;
    private int premiere;

    public Poster(String cinemaName, int releaseDate, int ageCategory, String genre, int premiere) {
        this.cinemaName = cinemaName;
        this.releaseDate = releaseDate;
        this.ageCategory = ageCategory;
        this.genre = genre;
        this.premiere = premiere;
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }


    public int getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(int releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(int ageCategory) {
        this.ageCategory = ageCategory;
    }


    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getPremiere() {
        return premiere;
    }

    public void setPremiere(int premiere) {
        this.premiere = premiere;
    }

}

