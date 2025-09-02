import java.util.Scanner;

public class MovieTicketBooking {
    public static void main(String[] args) {
        Movie[] movies = {
            new Movie(1, "Animal", 150),
            new Movie(2, "Kal Ho Na Ho", 120),
            new Movie(3, "The Batman", 130),
            new Movie(4, "Raaz", 145)
        };

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Movie Ticket Booking System");
        System.out.println("===========================");
        System.out.println("Available Movies:");
        
        for (Movie movie : movies) {
            System.out.println(movie.getId() + ". " + movie.getName() + " - " + movie.getDuration() + " minutes");
        }

        System.out.print("Enter the movie number you want to book: ");
        int movieId = scanner.nextInt();
        
        Movie selectedMovie = null;
        for (Movie movie : movies) {
            if (movie.getId() == movieId) {
                selectedMovie = movie;
                break;
            }
        }
        
        if (selectedMovie == null) {
            System.out.println("Invalid movie selection!");
            return;
        }

        System.out.print("Enter the number of tickets you want to book: ");
        int tickets = scanner.nextInt();

        double totalCost = selectedMovie.getTicketPrice() * tickets;
        System.out.println("Total cost: $" + totalCost);
        
        System.out.print("Do you want to confirm the booking? (yes/no): ");
        String confirm = scanner.next();
        
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println("Booking Confirmed!");
            System.out.println("You have successfully booked " + tickets + " tickets for " + selectedMovie.getName());
            System.out.println("Total amount: $" + totalCost);
        } else {
            System.out.println("Booking Cancelled.");
        }

        scanner.close();
    }
}
   class Movie {
    private int id;
    private String name;
    private int duration; 
    private double ticketPrice; 

    
    public Movie(int id, String name, int duration) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.ticketPrice = 12.0; 
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
