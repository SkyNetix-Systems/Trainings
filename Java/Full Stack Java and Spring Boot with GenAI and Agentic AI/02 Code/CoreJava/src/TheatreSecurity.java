class InvalidTicketException extends RuntimeException {
    InvalidTicketException(String message) {
        super(message);
    }
}

class MovieSecurity {
    void enterTheatre(
            String ticketCode,
            String screen,
            String seatNumber
    ) throws InvalidTicketException {
        if (!ticketCode.startsWith("TKT")) {
            throw new InvalidTicketException("Invalid ticket number: " + ticketCode);
        }

        System.out.println("Welcome to cinema");
        System.out.println("Screen: " + screen);
        System.out.println("Seat number: " + seatNumber);
    }
}

public class TheatreSecurity {
    static void main() {
        MovieSecurity movieSecurity = new MovieSecurity();

        try {
            movieSecurity.enterTheatre(
                    "AMC-123",
                    "14",
                    "90B"
            );
        } catch (InvalidTicketException e) {
            System.out.println(e.getClass());
            System.out.println(e.getMessage());
        }

    }
}
