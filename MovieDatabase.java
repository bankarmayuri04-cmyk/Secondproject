import java.util.ArrayList;
import java.util.Scanner;

// Movie class to store movie details
class Movie {
    String title;
    String director;
    int year;
    String genre;

    Movie(String title, String director, int year, String genre) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.genre = genre;
    }

    void displayMovie() {
        System.out.println("---------------");
        System.out.println("Title    : " + title);
        System.out.println("Director : " + director);
        System.out.println("Year     : " + year);
        System.out.println("Genre    : " + genre);
        System.out.println("---------------");
    }
}

// Main class
public class MovieDatabase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Movie> movies = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== MOVIE DATABASE =====");
            System.out.println("1. Add New Movie");
            System.out.println("2. Search Movie by Title");
            System.out.println("3. Display All Movies");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Movie Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Director: ");
                    String director = sc.nextLine();

                    System.out.print("Enter Release Year: ");
                    int year = sc.nextInt();
                    sc.nextLine(); // Clear buffer after int

                    System.out.print("Enter Genre: ");
                    String genre = sc.nextLine();

                    movies.add(new Movie(title, director, year, genre));
                    System.out.println("Movie added successfully!");
                    break;

                case 2:
                    System.out.print("Enter movie title to search: ");
                    String searchTitle = sc.nextLine();
                    boolean found = false;

                    for (Movie m : movies) {
                        if (m.title.equalsIgnoreCase(searchTitle)) {
                            System.out.println("Movie Found:");
                            m.displayMovie();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Movie not found!");
                    }
                    break;

                case 3:
                    if (movies.isEmpty()) {
                        System.out.println("No movies in the database.");
                    } else {
                        System.out.println("\n--- MOVIE LIST ---");
                        for (Movie m : movies) {
                            m.displayMovie();
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
