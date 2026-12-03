package Day_16;

import java.util.Comparator;

public class MovieComparatorById implements Comparator<Movie> {
    @Override
    public int compare(Movie m1, Movie m2) {
        return (m1.id - m2.id);
    }
}
