package Day_16;

//public class Movie implements Comparable<Movie>{
public class Movie{
    int id;
    String name;
    double price;

    public Movie(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

//    @Override
//    public int compareTo(Movie o) {
//        return this.id - o.id;
//    }

    @Override
    public String toString() {
        return "id = " + id + ", name = " + name  + ", price = " + price;
    }
}
