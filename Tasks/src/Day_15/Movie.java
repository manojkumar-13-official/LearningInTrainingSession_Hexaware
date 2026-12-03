package Day_15;

import java.util.Objects;

class Movie
{
    int movieId;
    String movieName;
    String category;
    double ticketPrice;

    public Movie(int movieId, String movieName, String category, double ticketPrice) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.category = category;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return movieId == movie.movieId && Double.compare(ticketPrice, movie.ticketPrice) == 0 && Objects.equals(movieName, movie.movieName) && Objects.equals(category, movie.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieId, movieName, category, ticketPrice);
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieId=" + movieId +
                ", movieName='" + movieName + '\'' +
                ", category='" + category + '\'' +
                ", ticketPrice=" + ticketPrice +
                '}';
    }
}
