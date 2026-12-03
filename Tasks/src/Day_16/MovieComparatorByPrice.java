package Day_16;

import java.util.Comparator;

public class MovieComparatorByPrice implements Comparator<Movie> {
    @Override
    public int compare(Movie m1, Movie m2) {
        return (int)(m1.price - m2.price);
    }
}
