package Day_16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MovieComparable {
    public static void main(String[] args) {
        List<Movie> movieList = new ArrayList<>();
        movieList.add(new Movie(4,"Doomsday",399.99));
        movieList.add(new Movie(2,"Brand New Day",249.99));
        movieList.add(new Movie(1,"Infinity war",279.99));
        movieList.add(new Movie(3,"EndGame",299.99));

        for(Movie m:movieList){
            System.out.println(m.toString());
        }

        //Collections.sort(movieList, new MovieComparatorById());
        Collections.sort(movieList, new MovieComparatorByPrice());
        System.out.println("After sorting");
        for(Movie m:movieList){
            System.out.println(m.toString());
        }
    }
}
